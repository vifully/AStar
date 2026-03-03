package com.astar;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

import org.w3c.dom.Node;

//By: Brandon Beckwith
class AStar {

    // NOTE: This is the only class you need to edit.
    //Feel free to add whatever methods you need here!

    /**
     * Runs A star on the given board
     * @param board The board to run A Star on
     * @param start The starting Point
     * @param end The ending Point
     * @return The spaces in order from the start Point to the end Point
     */
    public static ArrayList<Space> findPath(Board board, Point start, Point end) {
        ArrayList<Space> path = new ArrayList<Space>();
        PriorityQueue<Node> openList = new PriorityQueue<>();
        HashSet<Point> closedList = new HashSet<>();
        HashMap<Point, Node> allNodes = new HashMap<>();

        Node startNode = new Node(start, null, 0, manhattanDistance(start, end));
        openList.add(startNode);
        allNodes.put(start, startNode);

        while (!openList.isEmpty()) {
            Node current = openList.poll();
            closedList.add(current.point);

            if (current.point.equals(end)) {
                return reconstructPath(current, board);
            }

            for (Point neighbor : getNeighbors(current.point, board)) {
                if (closedList.contains(neighbor)) continue;

                int gCost = current.g + 1;
                int hCost = manhattanDistance(neighbor, end);
                Node neighborNode = allNodes.getOrDefault(neighbor, new Node(neighbor, null, Integer.MAX_VALUE, hCost));

                if (gCost < neighborNode.g) {
                    neighborNode.g = gCost;
                    neighborNode.f = gCost + hCost;
                    neighborNode.parent = current;

                    if (!allNodes.containsKey(neighbor)) {
                        openList.add(neighborNode);
                        allNodes.put(neighbor, neighborNode);
                    }
                }
            }
        }

        return path; // Return empty if no path found
    }

    private static int manhattanDistance(Point a, Point b) {
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
    }

    private static ArrayList<Point> getNeighbors(Point p, Board board) {
        ArrayList<Point> neighbors = new ArrayList<>();
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        for (int[] dir : directions) {
            Point newPoint = new Point(p.x + dir[0], p.y + dir[1]);
            if (board.isNavigable(newPoint)) {
                neighbors.add(newPoint);
            }
        }
        return neighbors;
    }

    private static ArrayList<Space> reconstructPath(Node node, Board board) {
        ArrayList<Space> path = new ArrayList<>();
        while (node != null) {
            path.add(board.getSpace(node.point));
            node = node.parent;
        }
        Collections.reverse(path);
        return path;
    }

    private static ArrayList<Space> reconstructPath(Node node, Board board) {
        ArrayList<Space> path = new ArrayList<>();
        while (node != null) {
            path.add(board.getSpace(node.point));
            node = node.parent;
        }
        Collections.reverse(path);
        return path;
    }

    private static ArrayList<Space> dijkstraSearch(Board board, Point start, Point end) {
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingInt(n -> n.g));
        
        HashSet<Point> closedList = new HashSet<>();
        
        // a map to store all nodes and their corresponding points
        HashMap<Point, Node> allNodes = new HashMap<>();
    
        // initialize the starting node with a g-cost of 0 
        Node startNode = new Node(start, null, 0, 0);  // node at the start point
        openList.add(startNode);  
        allNodes.put(start, startNode); //store
    
        // continue the search until the empty list
        while (!openList.isEmpty()) {
            // get the node with the lowest g-cost 
            Node current = openList.poll();
            
            // add the current point to the closed list (it has been processed)
            closedList.add(current.point);
    
            // return
            if (current.point.equals(end)) {
                return reconstructPath(current, board);  // reconstruct the path from the end to the start
            }
    
            // check all neighbors of the current node
            for (Point neighbor : getNeighbors(current.point, board)) {
                // skip neighbors that have already been processed (in the closed list)
                if (closedList.contains(neighbor)) continue;
    
                // calculate the new g-cost (1 for each step from the current node)
                int gCost = current.g + 1;
    
                // get the neighbor node, or create a new node if it's not already in the map
                Node neighborNode = allNodes.getOrDefault(neighbor, new Node(neighbor, null, Integer.MAX_VALUE, 0));
    
                // if this new g-cost is better (lower) than the previous one, update
                if (gCost < neighborNode.g) {
                    neighborNode.g = gCost;  // update g-cost
                    neighborNode.f = gCost;  // update  f-cost 
                    neighborNode.parent = current;  // set 
    
                    // if the neighbor isn't already in the open list, add it
                    if (!allNodes.containsKey(neighbor)) {
                        openList.add(neighborNode);
                        allNodes.put(neighbor, neighborNode);
                    }
                }
            }
        }
    
        //  return an empty list
        return new ArrayList<>();
    }    

}

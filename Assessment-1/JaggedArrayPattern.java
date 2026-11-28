package com.mycompany.main;

public class JaggedArrayPattern {
    public static void main(String[] args) {
        int[][] arr = new int[4][];

        // Create rows of different lengths
        arr[0] = new int[1];
        arr[1] = new int[2];
        arr[2] = new int[3];
        arr[3] = new int[4];

        int num = 1;

        // Fill the jagged array with numbers
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = num++;
            }
        }

        // Print the triangular pattern
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
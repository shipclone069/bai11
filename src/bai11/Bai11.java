/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai11;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class Bai11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("nhap nhap bang cuu can tim : ");
        int n = scanner.nextInt();
        
        System.out.println("bang cuu chuong " + n + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        
        scanner.close();
    }
}

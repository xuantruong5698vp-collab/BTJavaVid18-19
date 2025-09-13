package com.nxt;

import java.util.Scanner;

public class ProgramSwitchCase {
    public static void main(String[] args) {
        String fullName = "Trường";

        switch (fullName){
            case "Trường":
                System.out.println("Xin chào Trường");
                break;
            case "Nam":
                System.out.println("Xin chào Nam");
                break;
            default:
                System.out.println("Tên của bạn không có trong danh sách");
        }
    }
}

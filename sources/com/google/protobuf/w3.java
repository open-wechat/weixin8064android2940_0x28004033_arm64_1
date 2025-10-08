package com.google.protobuf;

/* loaded from: classes14.dex */
public class w3 extends Exception {
    public w3(e4 e4Var, String str) {
        String strI = e4Var.i();
        StringBuilder sb6 = new StringBuilder(String.valueOf(strI).length() + 2 + String.valueOf(str).length());
        sb6.append(strI);
        sb6.append(": ");
        sb6.append(str);
        super(sb6.toString());
        e4Var.i();
        e4Var.j();
    }

    public w3(d4 d4Var, String str, q3 q3Var) {
        String name = d4Var.getName();
        StringBuilder sb6 = new StringBuilder(String.valueOf(name).length() + 2 + String.valueOf(str).length());
        sb6.append(name);
        sb6.append(": ");
        sb6.append(str);
        super(sb6.toString());
        d4Var.getName();
    }
}

package com.google.protobuf;

import java.util.logging.Logger;

/* loaded from: classes14.dex */
public abstract class i4 {

    /* renamed from: a */
    public static final Logger f26807a = Logger.getLogger(i4.class.getName());

    public static String a(d4 d4Var, r3 r3Var, String str) {
        if (r3Var != null) {
            String str2 = r3Var.f27083e;
            StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
            sb6.append(str2);
            sb6.append('.');
            sb6.append(str);
            return sb6.toString();
        }
        String strG = d4Var.f26620d.g();
        if (strG.isEmpty()) {
            return str;
        }
        StringBuilder sb7 = new StringBuilder(strG.length() + 1 + String.valueOf(str).length());
        sb7.append(strG);
        sb7.append('.');
        sb7.append(str);
        return sb7.toString();
    }
}

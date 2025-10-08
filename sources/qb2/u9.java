package qb2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.UUID;
import wq4.uc2;
import wq4.wc2;

/* loaded from: classes7.dex */
public abstract class u9 {
    public static final x9 a(v9 v9Var, long j16, Map map) {
        w9 w9Var;
        String str;
        x9 x9VarA;
        wc2 wc2Var = (wc2) map.get(Long.valueOf(j16));
        if (wc2Var == null) {
            throw new IllegalArgumentException("Poll question not found. " + j16);
        }
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        int integer = wc2Var.getInteger(4);
        int i16 = 1;
        if (integer == 1) {
            w9Var = w9.f335085d;
        } else {
            if (integer != 4) {
                throw new IllegalArgumentException("Unsupported question type. " + j16 + ", " + wc2Var.getInteger(4));
            }
            w9Var = w9.f335086e;
        }
        String string2 = wc2Var.getString(1);
        if (string2 == null) {
            throw new IllegalArgumentException("Empty poll question stem. " + j16);
        }
        LinkedList<uc2> list = wc2Var.getList(2);
        if (list == null) {
            throw new IllegalArgumentException("Empty poll question options. " + j16);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (uc2 uc2Var : list) {
            kotlin.jvm.internal.o.d(uc2Var);
            String string3 = uc2Var.getString(i16);
            if (string3 == null) {
                throw new IllegalArgumentException("Empty poll question option content. " + uc2Var.getLong(0));
            }
            int integer2 = uc2Var.getInteger(5);
            if (integer2 == i16) {
                str = string2;
                x9VarA = null;
            } else {
                if (integer2 != 2) {
                    throw new IllegalArgumentException("Unsupported poll question option action. " + uc2Var.getLong(0) + ", " + uc2Var.getInteger(5));
                }
                str = string2;
                x9VarA = a(x9.f335120f, uc2Var.getLong(6), map);
            }
            arrayList.add(new y9(String.valueOf(uc2Var.getLong(0)), string3, x9VarA));
            string2 = str;
            i16 = 1;
        }
        return new x9(String.valueOf(j16), string, w9Var, string2, arrayList);
    }
}

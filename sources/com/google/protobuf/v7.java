package com.google.protobuf;

import java.util.AbstractMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class v7 {

    /* renamed from: a */
    public final u7 f27228a;

    /* renamed from: b */
    public final Object f27229b;

    /* renamed from: c */
    public final Object f27230c;

    public v7(ub ubVar, Object obj, ub ubVar2, Object obj2) {
        this.f27228a = new u7(ubVar, obj, ubVar2, obj2);
        this.f27229b = obj;
        this.f27230c = obj2;
    }

    public static int a(u7 u7Var, Object obj, Object obj2) {
        return b5.f(u7Var.f27195a, 1, obj) + b5.f(u7Var.f27197c, 2, obj2);
    }

    public static Map.Entry b(d0 d0Var, u7 u7Var, t4 t4Var) {
        Object objC = u7Var.f27196b;
        Object objC2 = u7Var.f27198d;
        while (true) {
            int iF = d0Var.F();
            if (iF == 0) {
                break;
            }
            ub ubVar = u7Var.f27195a;
            if (iF == (ubVar.f27214e | 8)) {
                objC = c(d0Var, t4Var, ubVar, objC);
            } else {
                ub ubVar2 = u7Var.f27197c;
                if (iF == (ubVar2.f27214e | 16)) {
                    objC2 = c(d0Var, t4Var, ubVar2, objC2);
                } else if (!d0Var.I(iF)) {
                    break;
                }
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objC, objC2);
    }

    public static Object c(d0 d0Var, t4 t4Var, ub ubVar, Object obj) {
        int iOrdinal = ubVar.ordinal();
        if (iOrdinal == 9) {
            throw new RuntimeException("Groups are not allowed in maps.");
        }
        if (iOrdinal == 10) {
            n8 builder = ((o8) obj).toBuilder();
            d0Var.w(builder, t4Var);
            return builder.buildPartial();
        }
        if (iOrdinal == 13) {
            return Integer.valueOf(d0Var.o());
        }
        b5 b5Var = b5.f26536d;
        return ac.a(d0Var, ubVar, zb.f27426e);
    }

    public static void d(k0 k0Var, u7 u7Var, Object obj, Object obj2) {
        b5.w(k0Var, u7Var.f27195a, 1, obj);
        b5.w(k0Var, u7Var.f27197c, 2, obj2);
    }
}

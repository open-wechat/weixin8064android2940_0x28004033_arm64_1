package com.google.protobuf;

/* loaded from: classes14.dex */
public abstract class ac {
    public static Object a(d0 d0Var, ub ubVar, zb zbVar) {
        switch (ubVar.ordinal()) {
            case 0:
                return Double.valueOf(d0Var.n());
            case 1:
                return Float.valueOf(d0Var.r());
            case 2:
                return Long.valueOf(d0Var.u());
            case 3:
                return Long.valueOf(d0Var.H());
            case 4:
                return Integer.valueOf(d0Var.t());
            case 5:
                return Long.valueOf(d0Var.q());
            case 6:
                return Integer.valueOf(d0Var.p());
            case 7:
                return Boolean.valueOf(d0Var.l());
            case 8:
                return zbVar.a(d0Var);
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return d0Var.m();
            case 12:
                return Integer.valueOf(d0Var.G());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(d0Var.z());
            case 15:
                return Long.valueOf(d0Var.A());
            case 16:
                return Integer.valueOf(d0Var.B());
            case 17:
                return Long.valueOf(d0Var.C());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}

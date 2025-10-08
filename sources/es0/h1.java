package es0;

import j1.e4;
import j1.k3;

/* loaded from: classes12.dex */
public abstract class h1 {
    public static final void a(String path, i1 i1Var, j1.o oVar, int i16, int i17) {
        int i18;
        kotlin.jvm.internal.o.g(path, "path");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1740681195);
        if ((i17 & 1) != 0) {
            i18 = i16 | 6;
        } else if ((i16 & 14) == 0) {
            i18 = (y0Var.e(path) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        int i19 = i17 & 2;
        if (i19 != 0) {
            i18 |= 16;
        }
        if (i19 == 2 && (i18 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            y0Var.Q();
            if ((i16 & 1) != 0 && !y0Var.u()) {
                y0Var.O();
            } else if (i19 != 0) {
                y0Var.U(1058318404);
                Object obj = j1.e1.f275590a;
                y0Var.U(-1054234619);
                Object objY = y0Var.y();
                int i26 = j1.o.f275753a;
                if (objY == j1.n.f275719a) {
                    objY = new i1();
                    y0Var.g0(objY);
                }
                i1Var = (i1) objY;
                y0Var.o(false);
                y0Var.o(false);
            }
            y0Var.p();
            Object obj2 = j1.e1.f275590a;
            k3.f0.a(e1.f223386d, null, new f1(new kotlin.jvm.internal.c0(), path, i1Var), y0Var, 0, 2);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new g1(path, i1Var, i16, i17);
        }
    }
}

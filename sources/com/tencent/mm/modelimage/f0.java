package com.tencent.mm.modelimage;

import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public abstract class f0 {
    public static String a(String str) {
        if (!w6.k(str)) {
            return null;
        }
        return rj.k.g((str + "-" + w6.l(str)).getBytes());
    }

    public static String b(e0 e0Var) {
        return e0Var == null ? "" : e0Var.j() ? c2.ya().i2(Long.valueOf(e0Var.f66894s)).f66880e : e0Var.f66880e;
    }

    public static String c(i8 i8Var, e0 e0Var) {
        if (e0Var == null) {
            return "";
        }
        String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378983h, e0Var.f66881f, "", "", true, false);
        if (w6.k(strCa)) {
            return strCa;
        }
        return ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.t.f378974a.d(e0Var.l()), e0Var.f66880e, "", "", true, false);
    }

    public static e0 d(e0 e0Var) {
        if (e0Var == null) {
            return null;
        }
        return e0Var.j() ? c2.ya().i2(Long.valueOf(e0Var.f66894s)) : e0Var;
    }

    public static boolean e(e0 e0Var) {
        if (e0Var == null) {
            return false;
        }
        int i16 = e0Var.f66878c;
        int i17 = e0Var.f66879d;
        long j16 = e0Var.f66877b;
        if (e0Var.j()) {
            e0 e0VarI2 = c2.ya().i2(Long.valueOf(e0Var.f66894s));
            i16 = e0VarI2.f66878c;
            i17 = e0VarI2.f66879d;
            j16 = e0VarI2.f66877b;
        }
        if (i17 == 0) {
            return true;
        }
        return (i16 == i17 && i17 != 0) || j16 != 0;
    }
}

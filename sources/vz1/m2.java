package vz1;

import wq4.bl0;
import wq4.bm0;

/* loaded from: classes7.dex */
public abstract class m2 {
    public static final String a(bl0 bl0Var) {
        if (bl0Var == null) {
            return "";
        }
        String str = bl0Var.f395670o;
        if (str == null || str.length() == 0) {
            str = kotlin.jvm.internal.o.b(nt0.w1.s(), bl0Var.f395664f) ? bl0Var.f395666h : bl0Var.f395664f;
        }
        return str == null ? "" : str;
    }

    public static final String b(bm0 bm0Var) {
        if (bm0Var == null) {
            return "";
        }
        String str = bm0Var.f395711o;
        if (str == null || str.length() == 0) {
            str = kotlin.jvm.internal.o.b(nt0.w1.s(), bm0Var.f395705f) ? bm0Var.f395707h : bm0Var.f395705f;
        }
        return str == null ? "" : str;
    }
}

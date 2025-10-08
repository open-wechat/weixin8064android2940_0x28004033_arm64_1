package com.google.protobuf;

/* loaded from: classes14.dex */
public abstract class qa {
    public final boolean a(Object obj, l9 l9Var) throws y6 {
        int tag = l9Var.getTag();
        int i16 = tag >>> 3;
        int i17 = tag & 7;
        if (i17 == 0) {
            ((xa) obj).d((i16 << 3) | 0, Long.valueOf(l9Var.u()));
            return true;
        }
        if (i17 == 1) {
            ((xa) obj).d((i16 << 3) | 1, Long.valueOf(l9Var.v()));
            return true;
        }
        if (i17 == 2) {
            ((xa) obj).d((i16 << 3) | 2, l9Var.h());
            return true;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                return false;
            }
            if (i17 != 5) {
                throw y6.d();
            }
            ((xa) obj).d((i16 << 3) | 5, Integer.valueOf(l9Var.J()));
            return true;
        }
        xa xaVar = new xa();
        int i18 = i16 << 3;
        int i19 = i18 | 4;
        while (l9Var.o() != Integer.MAX_VALUE && a(xaVar, l9Var)) {
        }
        if (i19 != l9Var.getTag()) {
            throw y6.a();
        }
        xaVar.f27327e = false;
        ((xa) obj).d(i18 | 3, xaVar);
        return true;
    }

    public abstract Object b();

    public abstract void c(Object obj, Object obj2);
}

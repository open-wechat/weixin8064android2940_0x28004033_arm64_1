package gk5;

import nj5.h2;

/* loaded from: classes14.dex */
public abstract class b1 {
    public static final ti5.g0 a(z0 z0Var, h2 h2Var) {
        kotlin.jvm.internal.o.g(z0Var, "<this>");
        switch (h2Var == null ? -1 : a1.f247936b[h2Var.ordinal()]) {
            case 1:
                ti5.g0 INTERNAL = ti5.f0.f364868d;
                kotlin.jvm.internal.o.f(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                ti5.g0 PRIVATE = ti5.f0.f364865a;
                kotlin.jvm.internal.o.f(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                ti5.g0 PRIVATE_TO_THIS = ti5.f0.f364866b;
                kotlin.jvm.internal.o.f(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                ti5.g0 PROTECTED = ti5.f0.f364867c;
                kotlin.jvm.internal.o.f(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                ti5.g0 PUBLIC = ti5.f0.f364869e;
                kotlin.jvm.internal.o.f(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                ti5.g0 LOCAL = ti5.f0.f364870f;
                kotlin.jvm.internal.o.f(LOCAL, "LOCAL");
                return LOCAL;
            default:
                ti5.g0 PRIVATE2 = ti5.f0.f364865a;
                kotlin.jvm.internal.o.f(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final ti5.c b(z0 z0Var, nj5.k0 k0Var) {
        kotlin.jvm.internal.o.g(z0Var, "<this>");
        int i16 = k0Var == null ? -1 : a1.f247935a[k0Var.ordinal()];
        ti5.c cVar = ti5.c.DECLARATION;
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? cVar : ti5.c.SYNTHESIZED : ti5.c.DELEGATION : ti5.c.FAKE_OVERRIDE : cVar;
    }
}

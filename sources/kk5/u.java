package kk5;

/* loaded from: classes14.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public static v a(u uVar, c3 type, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        uVar.getClass();
        kotlin.jvm.internal.o.g(type, "type");
        if (type instanceof v) {
            return (v) type;
        }
        if (!z17) {
            type.w0();
            boolean zF = true;
            if ((type.w0().i() instanceof ti5.e2) || (type instanceof lk5.n)) {
                ti5.j jVarI = type.w0().i();
                wi5.p1 p1Var = jVarI instanceof wi5.p1 ? (wi5.p1) jVarI : null;
                if (!((p1Var == null || p1Var.f392398r) ? false : true)) {
                    zF = (z16 && (type.w0().i() instanceof ti5.e2)) ? z2.f(type) : true ^ c.f291128a.a(lk5.a.a(false, true, lk5.w.f298643a, null, null, 24, null), h0.c(type), x1.f291225a);
                }
            } else {
                zF = false;
            }
            if (!zF) {
                return null;
            }
        }
        if (type instanceof e0) {
            e0 e0Var = (e0) type;
            kotlin.jvm.internal.o.b(e0Var.f291144e.w0(), e0Var.f291145f.w0());
        }
        return new v(h0.c(type).A0(false), z16);
    }
}

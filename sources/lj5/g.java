package lj5;

import ti5.x1;

/* loaded from: classes14.dex */
public abstract class g extends l implements gk5.d {

    /* renamed from: c */
    public final jk5.v f298443c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(jk5.c0 storageManager, k0 kotlinClassFinder) {
        super(kotlinClassFinder);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(kotlinClassFinder, "kotlinClassFinder");
        this.f298443c = ((jk5.u) storageManager).c(new f(this));
    }

    @Override // gk5.d
    public Object c(gk5.x0 container, nj5.u0 proto, kk5.o0 expectedType) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(expectedType, "expectedType");
        return t(container, proto, gk5.c.PROPERTY, expectedType, e.f298432d);
    }

    @Override // gk5.d
    public Object j(gk5.x0 container, nj5.u0 proto, kk5.o0 expectedType) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(proto, "proto");
        kotlin.jvm.internal.o.g(expectedType, "expectedType");
        return t(container, proto, gk5.c.PROPERTY_GETTER, expectedType, a.f298407d);
    }

    public final Object t(gk5.x0 x0Var, nj5.u0 u0Var, gk5.c cVar, kk5.o0 o0Var, di5.p pVar) {
        q0 q0Var;
        Object objInvoke;
        Object g0Var;
        q0 q0VarA = l.f298452b.a(x0Var, true, true, pj5.f.B.c(u0Var.f312337g), rj5.j.d(u0Var), this.f298453a, ((t) this).f298482g);
        if (q0VarA != null) {
            q0Var = q0VarA;
        } else {
            if (x0Var instanceof gk5.v0) {
                x1 x1Var = ((gk5.v0) x0Var).f248064c;
                s0 s0Var = x1Var instanceof s0 ? (s0) x1Var : null;
                if (s0Var != null) {
                    q0VarA = s0Var.f298478b;
                    q0Var = q0VarA;
                }
            }
            q0Var = null;
        }
        if (q0Var == null) {
            return null;
        }
        rj5.g gVar = ((yi5.g) q0Var).f437113b.f305642b;
        rj5.g version = x.f298489e;
        gVar.getClass();
        kotlin.jvm.internal.o.g(version, "version");
        u0 u0VarN = n(u0Var, x0Var.f248062a, x0Var.f248063b, cVar, gVar.a(version.f327796b, version.f327797c, version.f327798d));
        if (u0VarN == null || (objInvoke = pVar.invoke(((jk5.r) this.f298443c).invoke(q0Var), u0VarN)) == null) {
            return null;
        }
        if (!qi5.b0.a(o0Var)) {
            return objInvoke;
        }
        yj5.g gVar2 = (yj5.g) objInvoke;
        if (gVar2 instanceof yj5.d) {
            g0Var = new yj5.e0(((Number) ((yj5.d) gVar2).f437457a).byteValue());
        } else if (gVar2 instanceof yj5.a0) {
            g0Var = new yj5.h0(((Number) ((yj5.a0) gVar2).f437457a).shortValue());
        } else if (gVar2 instanceof yj5.o) {
            g0Var = new yj5.f0(((Number) ((yj5.o) gVar2).f437457a).intValue());
        } else {
            if (!(gVar2 instanceof yj5.y)) {
                return gVar2;
            }
            g0Var = new yj5.g0(((Number) ((yj5.y) gVar2).f437457a).longValue());
        }
        return g0Var;
    }
}

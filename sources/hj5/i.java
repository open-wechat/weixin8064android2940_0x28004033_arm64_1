package hj5;

import dk5.s;
import java.util.ArrayList;
import java.util.List;
import kk5.c2;
import kk5.d3;
import kk5.h0;
import kk5.k2;
import kk5.l2;
import kk5.n2;
import kk5.o0;
import kk5.q2;
import kk5.r0;
import kk5.r1;
import kk5.s0;
import kk5.x2;
import kk5.z0;
import kotlin.jvm.internal.o;
import mk5.m;
import oh5.l;
import ph5.b0;
import ph5.d0;
import ti5.e2;

/* loaded from: classes14.dex */
public final class i extends q2 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f262292d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f262293e;

    /* renamed from: b, reason: collision with root package name */
    public final g f262294b;

    /* renamed from: c, reason: collision with root package name */
    public final k2 f262295c;

    static {
        x2 x2Var = x2.f291227e;
        f262292d = b.a(x2Var, false, true, null, 5, null).b(c.f262279f);
        f262293e = b.a(x2Var, false, true, null, 5, null).b(c.f262278e);
    }

    public i(k2 k2Var, int i16, kotlin.jvm.internal.i iVar) {
        k2Var = (i16 & 1) != 0 ? null : k2Var;
        g gVar = new g();
        this.f262294b = gVar;
        this.f262295c = k2Var == null ? new k2(gVar, null, 2, null) : k2Var;
    }

    @Override // kk5.q2
    public l2 d(o0 key) {
        o.g(key, "key");
        return new n2(h(key, new a(x2.f291227e, null, false, false, null, null, 62, null)));
    }

    public final l g(z0 z0Var, ti5.g gVar, a aVar) throws Throwable {
        if (z0Var.w0().getParameters().isEmpty()) {
            return new l(z0Var, Boolean.FALSE);
        }
        if (qi5.o.z(z0Var)) {
            l2 l2Var = (l2) z0Var.u0().get(0);
            d3 d3VarB = l2Var.b();
            o0 type = l2Var.getType();
            o.f(type, "getType(...)");
            return new l(r0.e(z0Var.v0(), z0Var.w0(), b0.c(new n2(d3VarB, h(type, aVar))), z0Var.x0(), null, 16, null), Boolean.FALSE);
        }
        if (s0.a(z0Var)) {
            return new l(m.c(mk5.l.f305735t, z0Var.w0().toString()), Boolean.FALSE);
        }
        s sVarH = gVar.H(this);
        o.f(sVarH, "getMemberScope(...)");
        r1 r1VarV0 = z0Var.v0();
        c2 c2VarG = gVar.g();
        o.f(c2VarG, "getTypeConstructor(...)");
        List<e2> parameters = gVar.g().getParameters();
        o.f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(d0.q(parameters, 10));
        for (e2 e2Var : parameters) {
            o.d(e2Var);
            k2 k2Var = this.f262295c;
            arrayList.add(this.f262294b.a(e2Var, aVar, k2Var, k2Var.b(e2Var, aVar)));
        }
        return new l(r0.g(r1VarV0, c2VarG, arrayList, z0Var.x0(), sVarH, new h(gVar, this, z0Var, aVar)), Boolean.TRUE);
    }

    public final o0 h(o0 o0Var, a aVar) throws Throwable {
        ti5.j jVarI = o0Var.w0().i();
        if (jVarI instanceof e2) {
            aVar.getClass();
            return h(this.f262295c.b((e2) jVarI, a.a(aVar, null, null, true, false, null, null, 59, null)), aVar);
        }
        if (!(jVarI instanceof ti5.g)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + jVarI).toString());
        }
        ti5.j jVarI2 = h0.d(o0Var).w0().i();
        if (jVarI2 instanceof ti5.g) {
            l lVarG = g(h0.c(o0Var), (ti5.g) jVarI, f262292d);
            z0 z0Var = (z0) lVarG.f319907d;
            boolean zBooleanValue = ((Boolean) lVarG.f319908e).booleanValue();
            l lVarG2 = g(h0.d(o0Var), (ti5.g) jVarI2, f262293e);
            z0 z0Var2 = (z0) lVarG2.f319907d;
            return (zBooleanValue || ((Boolean) lVarG2.f319908e).booleanValue()) ? new k(z0Var, z0Var2) : r0.a(z0Var, z0Var2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + jVarI2 + "\" while for lower it's \"" + jVarI + '\"').toString());
    }
}

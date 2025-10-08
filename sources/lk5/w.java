package lk5;

import java.util.Collection;
import java.util.List;
import kk5.a2;
import kk5.w0;
import kotlin.jvm.internal.i0;

/* loaded from: classes14.dex */
public final class w implements d {

    /* renamed from: a, reason: collision with root package name */
    public static final w f298643a = new w();

    @Override // nk5.o
    public nk5.l A(nk5.c cVar) {
        return b.a0(this, cVar);
    }

    @Override // nk5.o
    public nk5.c B(nk5.d dVar) {
        return b.d0(this, dVar);
    }

    @Override // nk5.o
    public nk5.i C(nk5.d dVar) {
        return b.V(this, dVar);
    }

    @Override // nk5.o
    public boolean D(nk5.m mVar) {
        return b.F(this, mVar);
    }

    @Override // nk5.o
    public boolean E(nk5.i iVar) {
        return b.N(this, iVar);
    }

    @Override // nk5.o
    public nk5.j F(nk5.j jVar) {
        nk5.j jVarX;
        kotlin.jvm.internal.o.g(jVar, "<this>");
        nk5.e eVarE = b.e(this, jVar);
        return (eVarE == null || (jVarX = b.X(this, eVarE)) == null) ? jVar : jVarX;
    }

    @Override // nk5.o
    public boolean G(nk5.m mVar) {
        return b.D(this, mVar);
    }

    @Override // nk5.o
    public boolean H(nk5.m mVar) {
        return b.M(this, mVar);
    }

    @Override // nk5.o
    public Collection I(nk5.j jVar) {
        return b.Z(this, jVar);
    }

    @Override // nk5.o
    public Collection J(nk5.m mVar) {
        return b.c0(this, mVar);
    }

    @Override // nk5.o
    public int K(nk5.m mVar) {
        return b.Y(this, mVar);
    }

    @Override // kk5.w2
    public nk5.i L(nk5.i iVar) {
        nk5.j jVarH0;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = b.h(this, iVar);
        return (jVarH == null || (jVarH0 = b.h0(this, jVarH, true)) == null) ? iVar : jVarH0;
    }

    @Override // nk5.o
    public nk5.i M(nk5.l lVar) {
        return b.u(this, lVar);
    }

    @Override // nk5.o
    public boolean N(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        return (iVar instanceof nk5.j) && b.L(this, (nk5.j) iVar);
    }

    @Override // nk5.o
    public nk5.i O(nk5.i iVar, boolean z16) {
        return b.g0(this, iVar, z16);
    }

    @Override // nk5.o
    public nk5.m P(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = b.h(this, iVar);
        if (jVarH == null) {
            jVarH = c0(iVar);
        }
        return b.e0(this, jVarH);
    }

    @Override // nk5.o
    public boolean Q(nk5.m mVar) {
        return b.G(this, mVar);
    }

    @Override // nk5.o
    public boolean R(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = b.h(this, iVar);
        return (jVarH != null ? b.e(this, jVarH) : null) != null;
    }

    @Override // kk5.w2
    public nk5.i S(nk5.n nVar) {
        return b.t(this, nVar);
    }

    @Override // kk5.w2
    public boolean T(nk5.m mVar) {
        return b.I(this, mVar);
    }

    @Override // nk5.o
    public boolean U(nk5.l lVar) {
        return b.Q(this, lVar);
    }

    @Override // nk5.o
    public nk5.j V(nk5.g gVar) {
        return b.f0(this, gVar);
    }

    @Override // nk5.o
    public nk5.g W(nk5.i iVar) {
        return b.g(this, iVar);
    }

    @Override // nk5.o
    public boolean X(nk5.m mVar) {
        return b.E(this, mVar);
    }

    @Override // nk5.o
    public nk5.l Y(nk5.i iVar, int i16) {
        return b.m(this, iVar, i16);
    }

    @Override // nk5.o
    public nk5.r Z(nk5.l lVar) {
        return b.y(this, lVar);
    }

    @Override // nk5.o
    public nk5.b a(nk5.d dVar) {
        return b.k(this, dVar);
    }

    @Override // nk5.o
    public nk5.j a0(nk5.j jVar, boolean z16) {
        return b.h0(this, jVar, z16);
    }

    @Override // nk5.o
    public nk5.j b(nk5.g gVar) {
        return b.U(this, gVar);
    }

    @Override // nk5.o
    public boolean b0(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = b.h(this, iVar);
        return (jVarH != null ? b.d(this, jVarH) : null) != null;
    }

    @Override // nk5.q
    public boolean c(nk5.j jVar, nk5.j jVar2) {
        return b.C(this, jVar, jVar2);
    }

    @Override // nk5.o
    public nk5.j c0(nk5.i iVar) {
        nk5.j jVarU;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.g gVarG = b.g(this, iVar);
        if (gVarG != null && (jVarU = b.U(this, gVarG)) != null) {
            return jVarU;
        }
        nk5.j jVarH = b.h(this, iVar);
        kotlin.jvm.internal.o.d(jVarH);
        return jVarH;
    }

    @Override // nk5.o
    public boolean d(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.g gVarG = b.g(this, iVar);
        if (gVarG == null) {
            return false;
        }
        b.f(this, gVarG);
        return false;
    }

    @Override // nk5.o
    public boolean d0(nk5.m mVar) {
        return b.J(this, mVar);
    }

    @Override // nk5.o
    public a2 e(nk5.j jVar) {
        return b.b0(this, jVar);
    }

    @Override // nk5.o
    public nk5.l e0(nk5.i iVar) {
        return b.i(this, iVar);
    }

    @Override // nk5.o
    public nk5.r f(nk5.n nVar) {
        return b.z(this, nVar);
    }

    @Override // nk5.o
    public boolean f0(nk5.j jVar) {
        b.S(this, jVar);
        return false;
    }

    @Override // nk5.o
    public boolean g(nk5.n nVar, nk5.m mVar) {
        return b.B(this, nVar, mVar);
    }

    @Override // nk5.o
    public boolean g0(nk5.d dVar) {
        return b.P(this, dVar);
    }

    @Override // nk5.o
    public nk5.j h(nk5.i iVar) {
        nk5.j jVarF0;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.g gVarG = b.g(this, iVar);
        if (gVarG != null && (jVarF0 = b.f0(this, gVarG)) != null) {
            return jVarF0;
        }
        nk5.j jVarH = b.h(this, iVar);
        kotlin.jvm.internal.o.d(jVarH);
        return jVarH;
    }

    @Override // nk5.o
    public boolean h0(nk5.m mVar) {
        return b.K(this, mVar);
    }

    @Override // nk5.o
    public nk5.i i(nk5.i iVar) {
        return b.W(this, iVar);
    }

    @Override // nk5.o
    public nk5.j i0(nk5.j jVar, nk5.b bVar) {
        return b.j(this, jVar, bVar);
    }

    @Override // nk5.o
    public nk5.j j(nk5.e eVar) {
        return b.X(this, eVar);
    }

    @Override // nk5.o
    public boolean j0(nk5.j jVar) {
        return b.O(this, jVar);
    }

    @Override // nk5.o
    public nk5.n k(nk5.m mVar, int i16) {
        return b.p(this, mVar, i16);
    }

    @Override // nk5.o
    public nk5.d k0(nk5.j jVar) {
        return b.d(this, jVar);
    }

    @Override // nk5.o
    public boolean l(nk5.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        return b.J(this, b.e0(this, jVar));
    }

    @Override // nk5.o
    public boolean l0(nk5.i iVar) {
        return b.H(this, iVar);
    }

    @Override // nk5.o
    public nk5.l m(nk5.k kVar, int i16) {
        kotlin.jvm.internal.o.g(kVar, "<this>");
        if (kVar instanceof nk5.j) {
            return b.m(this, (nk5.i) kVar, i16);
        }
        if (kVar instanceof nk5.a) {
            E e16 = ((nk5.a) kVar).get(i16);
            kotlin.jvm.internal.o.f(e16, "get(...)");
            return (nk5.l) e16;
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + i0.a(kVar.getClass())).toString());
    }

    @Override // nk5.o
    public int m0(nk5.k kVar) {
        kotlin.jvm.internal.o.g(kVar, "<this>");
        if (kVar instanceof nk5.j) {
            return b.b(this, (nk5.i) kVar);
        }
        if (kVar instanceof nk5.a) {
            return ((nk5.a) kVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + i0.a(kVar.getClass())).toString());
    }

    @Override // kk5.w2
    public nk5.i n(nk5.i iVar) {
        return b.w(this, iVar);
    }

    @Override // nk5.o
    public nk5.n n0(nk5.m mVar) {
        return b.v(this, mVar);
    }

    @Override // nk5.o
    public List o(nk5.j jVar, nk5.m constructor) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        kotlin.jvm.internal.o.g(constructor, "constructor");
        return null;
    }

    @Override // nk5.o
    public boolean o0(nk5.d receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        return receiver instanceof xj5.a;
    }

    @Override // nk5.o
    public nk5.k p(nk5.j jVar) {
        return b.c(this, jVar);
    }

    @Override // nk5.o
    public nk5.j p0(nk5.i iVar) {
        return b.h(this, iVar);
    }

    @Override // nk5.o
    public int q(nk5.i iVar) {
        return b.b(this, iVar);
    }

    @Override // nk5.o
    public boolean q0(nk5.m mVar, nk5.m mVar2) {
        return b.a(this, mVar, mVar2);
    }

    @Override // lk5.d
    public nk5.i r(nk5.j jVar, nk5.j jVar2) {
        return b.l(this, jVar, jVar2);
    }

    @Override // nk5.o
    public boolean r0(nk5.j jVar) {
        return b.L(this, jVar);
    }

    @Override // nk5.o
    public nk5.l s(nk5.j jVar, int i16) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < b.b(this, jVar)) {
            z16 = true;
        }
        if (z16) {
            return b.m(this, jVar, i16);
        }
        return null;
    }

    @Override // nk5.o
    public boolean s0(nk5.i receiver) {
        kotlin.jvm.internal.o.g(receiver, "$receiver");
        return receiver instanceof w0;
    }

    @Override // nk5.o
    public nk5.e t(nk5.j jVar) {
        return b.e(this, jVar);
    }

    public boolean t0(nk5.i iVar, sj5.c cVar) {
        return b.A(this, iVar, cVar);
    }

    @Override // nk5.o
    public boolean u(nk5.j jVar) {
        b.R(this, jVar);
        return false;
    }

    @Override // nk5.o
    public boolean v(nk5.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        return b.E(this, b.e0(this, jVar));
    }

    @Override // nk5.o
    public nk5.i w(List types) {
        kotlin.jvm.internal.o.g(types, "types");
        return e.a(types);
    }

    @Override // nk5.o
    public nk5.m x(nk5.j jVar) {
        return b.e0(this, jVar);
    }

    @Override // nk5.o
    public boolean y(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        return b.M(this, P(iVar)) && !b.N(this, iVar);
    }

    @Override // nk5.o
    public boolean z(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        return b.L(this, c0(iVar)) != b.L(this, h(iVar));
    }
}

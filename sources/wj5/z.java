package wj5;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kk5.a2;
import kk5.w0;
import kotlin.jvm.internal.i0;

/* loaded from: classes14.dex */
public final class z implements lk5.d {

    /* renamed from: a, reason: collision with root package name */
    public final Map f392546a;

    /* renamed from: b, reason: collision with root package name */
    public final lk5.f f392547b;

    /* renamed from: c, reason: collision with root package name */
    public final lk5.l f392548c;

    /* renamed from: d, reason: collision with root package name */
    public final lk5.j f392549d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f392550e;

    public z(Map map, lk5.f equalityAxioms, lk5.l kotlinTypeRefiner, lk5.j kotlinTypePreparator, di5.p pVar) {
        kotlin.jvm.internal.o.g(equalityAxioms, "equalityAxioms");
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.o.g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f392546a = map;
        this.f392547b = equalityAxioms;
        this.f392548c = kotlinTypeRefiner;
        this.f392549d = kotlinTypePreparator;
        this.f392550e = pVar;
    }

    @Override // nk5.o
    public nk5.l A(nk5.c cVar) {
        return lk5.b.a0(this, cVar);
    }

    @Override // nk5.o
    public nk5.c B(nk5.d dVar) {
        return lk5.b.d0(this, dVar);
    }

    @Override // nk5.o
    public nk5.i C(nk5.d dVar) {
        return lk5.b.V(this, dVar);
    }

    @Override // nk5.o
    public boolean D(nk5.m mVar) {
        return lk5.b.F(this, mVar);
    }

    @Override // nk5.o
    public boolean E(nk5.i iVar) {
        return lk5.b.N(this, iVar);
    }

    @Override // nk5.o
    public nk5.j F(nk5.j jVar) {
        nk5.j jVarX;
        kotlin.jvm.internal.o.g(jVar, "<this>");
        nk5.e eVarE = lk5.b.e(this, jVar);
        return (eVarE == null || (jVarX = lk5.b.X(this, eVarE)) == null) ? jVar : jVarX;
    }

    @Override // nk5.o
    public boolean G(nk5.m mVar) {
        return lk5.b.D(this, mVar);
    }

    @Override // nk5.o
    public boolean H(nk5.m mVar) {
        return lk5.b.M(this, mVar);
    }

    @Override // nk5.o
    public Collection I(nk5.j jVar) {
        return lk5.b.Z(this, jVar);
    }

    @Override // nk5.o
    public Collection J(nk5.m mVar) {
        return lk5.b.c0(this, mVar);
    }

    @Override // nk5.o
    public int K(nk5.m mVar) {
        return lk5.b.Y(this, mVar);
    }

    @Override // kk5.w2
    public nk5.i L(nk5.i iVar) {
        nk5.j jVarH0;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = lk5.b.h(this, iVar);
        return (jVarH == null || (jVarH0 = lk5.b.h0(this, jVarH, true)) == null) ? iVar : jVarH0;
    }

    @Override // nk5.o
    public nk5.i M(nk5.l lVar) {
        return lk5.b.u(this, lVar);
    }

    @Override // nk5.o
    public boolean N(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        return (iVar instanceof nk5.j) && lk5.b.L(this, (nk5.j) iVar);
    }

    @Override // nk5.o
    public nk5.i O(nk5.i iVar, boolean z16) {
        return lk5.b.g0(this, iVar, z16);
    }

    @Override // nk5.o
    public nk5.m P(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = lk5.b.h(this, iVar);
        if (jVarH == null) {
            jVarH = c0(iVar);
        }
        return lk5.b.e0(this, jVarH);
    }

    @Override // nk5.o
    public boolean Q(nk5.m mVar) {
        return lk5.b.G(this, mVar);
    }

    @Override // nk5.o
    public boolean R(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = lk5.b.h(this, iVar);
        return (jVarH != null ? lk5.b.e(this, jVarH) : null) != null;
    }

    @Override // kk5.w2
    public nk5.i S(nk5.n nVar) {
        return lk5.b.t(this, nVar);
    }

    @Override // kk5.w2
    public boolean T(nk5.m mVar) {
        return lk5.b.I(this, mVar);
    }

    @Override // nk5.o
    public boolean U(nk5.l lVar) {
        return lk5.b.Q(this, lVar);
    }

    @Override // nk5.o
    public nk5.j V(nk5.g gVar) {
        return lk5.b.f0(this, gVar);
    }

    @Override // nk5.o
    public nk5.g W(nk5.i iVar) {
        return lk5.b.g(this, iVar);
    }

    @Override // nk5.o
    public boolean X(nk5.m mVar) {
        return lk5.b.E(this, mVar);
    }

    @Override // nk5.o
    public nk5.l Y(nk5.i iVar, int i16) {
        return lk5.b.m(this, iVar, i16);
    }

    @Override // nk5.o
    public nk5.r Z(nk5.l lVar) {
        return lk5.b.y(this, lVar);
    }

    @Override // nk5.o
    public nk5.b a(nk5.d dVar) {
        return lk5.b.k(this, dVar);
    }

    @Override // nk5.o
    public nk5.j a0(nk5.j jVar, boolean z16) {
        return lk5.b.h0(this, jVar, z16);
    }

    @Override // nk5.o
    public nk5.j b(nk5.g gVar) {
        return lk5.b.U(this, gVar);
    }

    @Override // nk5.o
    public boolean b0(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.j jVarH = lk5.b.h(this, iVar);
        return (jVarH != null ? lk5.b.d(this, jVarH) : null) != null;
    }

    @Override // nk5.q
    public boolean c(nk5.j jVar, nk5.j jVar2) {
        return lk5.b.C(this, jVar, jVar2);
    }

    @Override // nk5.o
    public nk5.j c0(nk5.i iVar) {
        nk5.j jVarU;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.g gVarG = lk5.b.g(this, iVar);
        if (gVarG != null && (jVarU = lk5.b.U(this, gVarG)) != null) {
            return jVarU;
        }
        nk5.j jVarH = lk5.b.h(this, iVar);
        kotlin.jvm.internal.o.d(jVarH);
        return jVarH;
    }

    @Override // nk5.o
    public boolean d(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.g gVarG = lk5.b.g(this, iVar);
        if (gVarG == null) {
            return false;
        }
        lk5.b.f(this, gVarG);
        return false;
    }

    @Override // nk5.o
    public boolean d0(nk5.m mVar) {
        return lk5.b.J(this, mVar);
    }

    @Override // nk5.o
    public a2 e(nk5.j jVar) {
        return lk5.b.b0(this, jVar);
    }

    @Override // nk5.o
    public nk5.l e0(nk5.i iVar) {
        return lk5.b.i(this, iVar);
    }

    @Override // nk5.o
    public nk5.r f(nk5.n nVar) {
        return lk5.b.z(this, nVar);
    }

    @Override // nk5.o
    public boolean f0(nk5.j jVar) {
        lk5.b.S(this, jVar);
        return false;
    }

    @Override // nk5.o
    public boolean g(nk5.n nVar, nk5.m mVar) {
        return lk5.b.B(this, nVar, mVar);
    }

    @Override // nk5.o
    public boolean g0(nk5.d dVar) {
        return lk5.b.P(this, dVar);
    }

    @Override // nk5.o
    public nk5.j h(nk5.i iVar) {
        nk5.j jVarF0;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        nk5.g gVarG = lk5.b.g(this, iVar);
        if (gVarG != null && (jVarF0 = lk5.b.f0(this, gVarG)) != null) {
            return jVarF0;
        }
        nk5.j jVarH = lk5.b.h(this, iVar);
        kotlin.jvm.internal.o.d(jVarH);
        return jVarH;
    }

    @Override // nk5.o
    public boolean h0(nk5.m mVar) {
        return lk5.b.K(this, mVar);
    }

    @Override // nk5.o
    public nk5.i i(nk5.i iVar) {
        return lk5.b.W(this, iVar);
    }

    @Override // nk5.o
    public nk5.j i0(nk5.j jVar, nk5.b bVar) {
        return lk5.b.j(this, jVar, bVar);
    }

    @Override // nk5.o
    public nk5.j j(nk5.e eVar) {
        return lk5.b.X(this, eVar);
    }

    @Override // nk5.o
    public boolean j0(nk5.j jVar) {
        return lk5.b.O(this, jVar);
    }

    @Override // nk5.o
    public nk5.n k(nk5.m mVar, int i16) {
        return lk5.b.p(this, mVar, i16);
    }

    @Override // nk5.o
    public nk5.d k0(nk5.j jVar) {
        return lk5.b.d(this, jVar);
    }

    @Override // nk5.o
    public boolean l(nk5.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        return lk5.b.J(this, lk5.b.e0(this, jVar));
    }

    @Override // nk5.o
    public boolean l0(nk5.i iVar) {
        return lk5.b.H(this, iVar);
    }

    @Override // nk5.o
    public nk5.l m(nk5.k kVar, int i16) {
        kotlin.jvm.internal.o.g(kVar, "<this>");
        if (kVar instanceof nk5.j) {
            return lk5.b.m(this, (nk5.i) kVar, i16);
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
            return lk5.b.b(this, (nk5.i) kVar);
        }
        if (kVar instanceof nk5.a) {
            return ((nk5.a) kVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + kVar + ", " + i0.a(kVar.getClass())).toString());
    }

    @Override // kk5.w2
    public nk5.i n(nk5.i iVar) {
        return lk5.b.w(this, iVar);
    }

    @Override // nk5.o
    public nk5.n n0(nk5.m mVar) {
        return lk5.b.v(this, mVar);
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
        return lk5.b.c(this, jVar);
    }

    @Override // nk5.o
    public nk5.j p0(nk5.i iVar) {
        return lk5.b.h(this, iVar);
    }

    @Override // nk5.o
    public int q(nk5.i iVar) {
        return lk5.b.b(this, iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @Override // nk5.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean q0(nk5.m r5, nk5.m r6) {
        /*
            r4 = this;
            java.lang.String r0 = "c1"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "c2"
            kotlin.jvm.internal.o.g(r6, r0)
            boolean r0 = r5 instanceof kk5.c2
            java.lang.String r1 = "Failed requirement."
            if (r0 == 0) goto L5c
            boolean r0 = r6 instanceof kk5.c2
            if (r0 == 0) goto L52
            boolean r0 = lk5.b.a(r4, r5, r6)
            r1 = 1
            if (r0 != 0) goto L51
            kk5.c2 r5 = (kk5.c2) r5
            kk5.c2 r6 = (kk5.c2) r6
            lk5.f r0 = r4.f392547b
            boolean r0 = r0.a(r5, r6)
            r2 = 0
            if (r0 == 0) goto L29
            goto L4a
        L29:
            java.util.Map r0 = r4.f392546a
            if (r0 != 0) goto L2e
            goto L4c
        L2e:
            java.lang.Object r3 = r0.get(r5)
            kk5.c2 r3 = (kk5.c2) r3
            java.lang.Object r0 = r0.get(r6)
            kk5.c2 r0 = (kk5.c2) r0
            if (r3 == 0) goto L42
            boolean r6 = kotlin.jvm.internal.o.b(r3, r6)
            if (r6 != 0) goto L4a
        L42:
            if (r0 == 0) goto L4c
            boolean r5 = kotlin.jvm.internal.o.b(r0, r5)
            if (r5 == 0) goto L4c
        L4a:
            r5 = r1
            goto L4d
        L4c:
            r5 = r2
        L4d:
            if (r5 == 0) goto L50
            goto L51
        L50:
            r1 = r2
        L51:
            return r1
        L52:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r1.toString()
            r5.<init>(r6)
            throw r5
        L5c:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r1.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wj5.z.q0(nk5.m, nk5.m):boolean");
    }

    @Override // lk5.d
    public nk5.i r(nk5.j jVar, nk5.j jVar2) {
        return lk5.b.l(this, jVar, jVar2);
    }

    @Override // nk5.o
    public boolean r0(nk5.j jVar) {
        return lk5.b.L(this, jVar);
    }

    @Override // nk5.o
    public nk5.l s(nk5.j jVar, int i16) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < lk5.b.b(this, jVar)) {
            z16 = true;
        }
        if (z16) {
            return lk5.b.m(this, jVar, i16);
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
        return lk5.b.e(this, jVar);
    }

    @Override // nk5.o
    public boolean u(nk5.j jVar) {
        lk5.b.R(this, jVar);
        return false;
    }

    @Override // nk5.o
    public boolean v(nk5.j jVar) {
        kotlin.jvm.internal.o.g(jVar, "<this>");
        return lk5.b.E(this, lk5.b.e0(this, jVar));
    }

    @Override // nk5.o
    public nk5.i w(List types) {
        kotlin.jvm.internal.o.g(types, "types");
        return lk5.e.a(types);
    }

    @Override // nk5.o
    public nk5.m x(nk5.j jVar) {
        return lk5.b.e0(this, jVar);
    }

    @Override // nk5.o
    public boolean y(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        return lk5.b.M(this, P(iVar)) && !lk5.b.N(this, iVar);
    }

    @Override // nk5.o
    public boolean z(nk5.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        return lk5.b.L(this, c0(iVar)) != lk5.b.L(this, h(iVar));
    }
}

package w2;

/* loaded from: classes12.dex */
public abstract class p1 {
    public static final o1 a(o1 style, i3.s direction) {
        int i16;
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(direction, "direction");
        int i17 = i1.f388544e;
        g1 style2 = style.f388587a;
        kotlin.jvm.internal.o.g(style2, "style");
        h3.l lVarC = style2.f388520a.c(h1.f388537d);
        long j16 = style2.f388521b;
        if (i3.u.c(j16)) {
            j16 = i1.f388540a;
        }
        long j17 = j16;
        b3.r rVar = style2.f388522c;
        if (rVar == null) {
            rVar = b3.r.f11484i;
        }
        b3.r rVar2 = rVar;
        b3.p pVar = style2.f388523d;
        b3.p pVar2 = new b3.p(pVar != null ? pVar.f11478a : 0);
        b3.q qVar = style2.f388524e;
        b3.q qVar2 = new b3.q(qVar != null ? qVar.f11479a : 1);
        b3.h hVar = style2.f388525f;
        if (hVar == null) {
            hVar = b3.h.f11465a;
        }
        b3.h hVar2 = hVar;
        String str = style2.f388526g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j18 = style2.f388527h;
        if (i3.u.c(j18)) {
            j18 = i1.f388541b;
        }
        long j19 = j18;
        h3.a aVar = style2.f388528i;
        h3.a aVar2 = new h3.a(aVar != null ? aVar.f258606a : 0.0f);
        h3.m mVar = style2.f388529j;
        if (mVar == null) {
            mVar = h3.m.f258625c;
        }
        h3.m mVar2 = mVar;
        d3.d dVarA = style2.f388530k;
        if (dVarA == null) {
            dVarA = d3.d.f207649f.a();
        }
        d3.d dVar = dVarA;
        long j26 = a2.y.f777j;
        long j27 = style2.f388531l;
        if (!(j27 != j26)) {
            j27 = i1.f388542c;
        }
        long j28 = j27;
        h3.g gVar = style2.f388532m;
        if (gVar == null) {
            gVar = h3.g.f258617b;
        }
        h3.g gVar2 = gVar;
        a2.z0 z0Var = style2.f388533n;
        if (z0Var == null) {
            z0Var = a2.z0.f783d;
        }
        g1 g1Var = new g1(lVarC, j17, rVar2, pVar2, qVar2, hVar2, str2, j19, aVar2, mVar2, dVar, j28, gVar2, z0Var, style2.f388534o, (kotlin.jvm.internal.i) null);
        int i18 = q.f388598b;
        p style3 = style.f388588b;
        kotlin.jvm.internal.o.g(style3, "style");
        h3.f fVar = style3.f388590a;
        h3.f fVar2 = new h3.f(fVar != null ? fVar.f258616a : 5);
        h3.h hVar3 = style3.f388591b;
        if (hVar3 != null && hVar3.f258621a == 3) {
            int iOrdinal = direction.ordinal();
            if (iOrdinal == 0) {
                i16 = 4;
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                i16 = 5;
            }
        } else if (hVar3 == null) {
            int iOrdinal2 = direction.ordinal();
            if (iOrdinal2 == 0) {
                i16 = 1;
            } else {
                if (iOrdinal2 != 1) {
                    throw new oh5.j();
                }
                i16 = 2;
            }
        } else {
            i16 = hVar3.f258621a;
        }
        h3.h hVar4 = new h3.h(i16);
        long j29 = style3.f388592c;
        if (i3.u.c(j29)) {
            j29 = q.f388597a;
        }
        h3.n nVar = style3.f388593d;
        if (nVar == null) {
            nVar = h3.n.f258628c;
        }
        return new o1(g1Var, new p(fVar2, hVar4, j29, nVar, style3.f388594e, style3.f388595f, null), style.f388589c);
    }
}

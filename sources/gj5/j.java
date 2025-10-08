package gj5;

/* loaded from: classes14.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f247635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f247635d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f247635d;
        sj5.c cVarA = kVar.a();
        jj5.a aVar = kVar.f247641b;
        if (cVarA == null) {
            return mk5.m.c(mk5.l.K, aVar.toString());
        }
        si5.e eVar = si5.e.f356692a;
        fj5.l lVar = kVar.f247640a;
        ti5.g gVarB = si5.e.b(eVar, cVarA, lVar.f229900a.f229880o.h(), null, 4, null);
        if (gVarB == null) {
            zi5.x xVar = new zi5.x(ci5.a.b(ci5.a.a(((zi5.j) aVar).f445129a)));
            fj5.d dVar = lVar.f229900a;
            fj5.p pVar = (fj5.p) dVar.f229876k;
            pVar.getClass();
            bk5.c cVar = pVar.f229911a;
            if (cVar == null) {
                kotlin.jvm.internal.o.o("resolver");
                throw null;
            }
            gVarB = cVar.a(xVar);
            if (gVarB == null) {
                gVarB = ti5.l0.c(dVar.f229880o, sj5.b.l(cVarA), dVar.f229869d.c().f248019l);
            }
        }
        return gVarB.k();
    }
}

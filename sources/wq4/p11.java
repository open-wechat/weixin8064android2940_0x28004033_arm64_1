package wq4;

/* loaded from: classes2.dex */
public class p11 extends com.tencent.mm.protobuf.e implements lo3 {
    public p11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.b(4, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(5, "prefetch_type", 2, false, 0), com.tencent.mm.protobuf.j.b(6, oa.b.LOCATION, 8, false, x71.class, null), com.tencent.mm.protobuf.j.b(7, "realtime_location", 8, false, x71.class, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 16579;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlbsstream";
        lVar.f66574a = this;
        lVar.f66575b = new q11();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return iVarAa;
    }

    @Override // wq4.lo3
    public final jd getBaseRequest() {
        return (jd) getCustom(0);
    }

    @Override // wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        set(0, jdVar);
        return this;
    }
}

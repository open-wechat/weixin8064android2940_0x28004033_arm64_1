package wq4;

/* loaded from: classes2.dex */
public class wh1 extends com.tencent.mm.protobuf.e implements lo3 {
    public wh1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "baseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(7, oa.b.ITEM_ID, 2, false, 0)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 23090;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivecreategiftactivity";
        lVar.f66574a = this;
        lVar.f66575b = new xh1();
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

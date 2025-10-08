package wq4;

/* loaded from: classes2.dex */
public class vu1 extends com.tencent.mm.protobuf.e implements lo3 {
    public vu1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "client_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.b(4, "nav_status", 8, true, uu1.class, null), com.tencent.mm.protobuf.j.b(5, "enter_status", 8, true, xi1.class, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11815;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivenavstreamstatus";
        lVar.f66574a = this;
        lVar.f66575b = new wu1();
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

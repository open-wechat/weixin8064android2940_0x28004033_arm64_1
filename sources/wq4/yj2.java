package wq4;

/* loaded from: classes2.dex */
public class yj2 extends com.tencent.mm.protobuf.e implements lo3 {
    public yj2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "op_type", 2, false, 0), com.tencent.mm.protobuf.j.c(3, "auth_token", 1, false, null), com.tencent.mm.protobuf.j.c(4, "finder_username", 1, false, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 9950;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderrealnameverify";
        lVar.f66574a = this;
        lVar.f66575b = new zj2();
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

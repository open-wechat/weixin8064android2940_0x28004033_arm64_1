package wq4;

import com.tencent.mm.opensdk.constants.ConstantsAPI;

/* loaded from: classes7.dex */
public class l32 extends com.tencent.mm.protobuf.e implements lo3 {
    public l32() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, 1, false, null), com.tencent.mm.protobuf.j.c(4, "resource_id", 1, false, null), com.tencent.mm.protobuf.j.c(5, "finder_username", 1, false, null)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 7996;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveswitchconcertticket";
        lVar.f66574a = this;
        lVar.f66575b = new m32();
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

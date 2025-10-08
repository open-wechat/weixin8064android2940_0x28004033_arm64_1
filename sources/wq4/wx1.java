package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class wx1 extends com.tencent.mm.protobuf.e implements lo3 {
    public wx1() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBaseReq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "live_cookies", 6, false, null), com.tencent.mm.protobuf.j.c(4, "live_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(7, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(8, "request_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "op_type", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "msg", 8, false, xa1.class, null), com.tencent.mm.protobuf.j.c(11, "session_id", 1, false, null), com.tencent.mm.protobuf.j.c(12, "markup_wecoin_count", 2, false, 0), com.tencent.mm.protobuf.j.c(13, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0)});
        this.__printBytes = true;
    }

    public com.tencent.mm.modelbase.i d() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 15675;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivepurchaseapplymic";
        lVar.f66574a = this;
        lVar.f66575b = new xx1();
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

package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class zs2 extends com.tencent.mm.protobuf.e implements lo3 {
    public zs2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "wxUsername", 1, false, null), com.tencent.mm.protobuf.j.c(4, "contact_type", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(6, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(7, "poster_finderusername", 1, false, null), com.tencent.mm.protobuf.j.c(8, "ms_provider_finderusername", 1, false, null), com.tencent.mm.protobuf.j.b(9, "relation_info", 8, false, zt0.class, null)});
        this.__printBytes = true;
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

package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class z11 extends com.tencent.mm.protobuf.e implements lo3 {
    public z11() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(2, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(5, "export_id", 1, false, null), com.tencent.mm.protobuf.j.b(6, "live_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.b(7, "ad_bypass_info", 8, false, gx3.class, null), com.tencent.mm.protobuf.j.b(8, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(9, "notification_info", 8, false, b21.class, null)});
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

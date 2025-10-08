package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class mq0 extends com.tencent.mm.protobuf.e implements lo3 {
    public mq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "audienceUsername", 1, false, null), com.tencent.mm.protobuf.j.c(6, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(7, "enable", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(8, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "live_scene", 2, false, 0)});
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

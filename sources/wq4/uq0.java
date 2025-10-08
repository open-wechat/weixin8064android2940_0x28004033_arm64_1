package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class uq0 extends com.tencent.mm.protobuf.e implements lo3 {
    public uq0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.b(3, "object_uid_list", 8, true, ef2.class, null), com.tencent.mm.protobuf.j.c(4, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(5, "liveReportScene", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "commentcene", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(8, "clientUserAgent", 1, false, null), com.tencent.mm.protobuf.j.c(9, "uxinfo", 1, false, null), com.tencent.mm.protobuf.j.c(10, "scenes", 2, true, 0), com.tencent.mm.protobuf.j.c(11, "is_refresh", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(12, "trigger_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "user_location", 8, false, wm0.class, null), com.tencent.mm.protobuf.j.c(14, "location_generated_time", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "async_load_info_buffer", 6, false, null)});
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

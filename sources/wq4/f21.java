package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class f21 extends com.tencent.mm.protobuf.e implements lo3 {
    public f21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "liveCookies", 6, false, null), com.tencent.mm.protobuf.j.c(4, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(6, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(7, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(8, "offline", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.c(9, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.b(10, "status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.c(11, "live_sei", 6, false, null), com.tencent.mm.protobuf.j.c(12, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.b(13, "recv_box_list", 8, true, kg1.class, null), com.tencent.mm.protobuf.j.b(14, "current_box", 8, false, kg1.class, null), com.tencent.mm.protobuf.j.b(15, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.c(18, "offline_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(19, "getlivemsg_report_info", 8, false, e21.class, null), com.tencent.mm.protobuf.j.b(20, "display_info", 8, false, nu1.class, null), com.tencent.mm.protobuf.j.b(21, "audience_status_info", 8, false, lf1.class, null), com.tencent.mm.protobuf.j.b(22, "sei_stat_info", 8, false, i12.class, null), com.tencent.mm.protobuf.j.b(24, "button_display_info", 8, false, qg1.class, null)});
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

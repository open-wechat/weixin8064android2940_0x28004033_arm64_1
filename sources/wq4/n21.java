package wq4;

import com.google.android.gms.common.stats.LoggingConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class n21 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public n21() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(6, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(7, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(8, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.b(9, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.b(10, "live_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.c(11, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.b(12, "lbs_tab_tips_info", 8, false, y71.class, null), com.tencent.mm.protobuf.j.b(13, "pressure_ctrl", 8, false, si2.class, null), com.tencent.mm.protobuf.j.c(14, "by_pass", 1, false, null), com.tencent.mm.protobuf.j.b(16, "comm_by_pass", 8, false, ct0.class, null), com.tencent.mm.protobuf.j.b(17, LoggingConstants.LOG_FILE_PREFIX, 8, true, u06.class, null), com.tencent.mm.protobuf.j.c(18, "pull_type", 2, false, 0), com.tencent.mm.protobuf.j.b(19, "before_join_live_room_status", 8, false, jg1.class, null), com.tencent.mm.protobuf.j.b(20, "read_stat", 8, true, pz1.class, null), com.tencent.mm.protobuf.j.c(21, "cur_object_index", 2, false, 0), com.tencent.mm.protobuf.j.c(22, "nav_container_read_ids", 3, true, new Long(0L)), com.tencent.mm.protobuf.j.c(23, "nav_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(24, "nav_container_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(25, "request_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(26, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.c(27, "live_cookies", 6, false, null)});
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

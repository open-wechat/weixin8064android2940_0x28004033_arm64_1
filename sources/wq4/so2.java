package wq4;

import com.google.android.gms.common.stats.LoggingConstants;

/* loaded from: classes2.dex */
public class so2 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public so2() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(5, "pullType", 2, false, 0), com.tencent.mm.protobuf.j.b(6, "finderBaseRequest", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(7, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(8, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(9, "sessionId", 1, false, null), com.tencent.mm.protobuf.j.b(10, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.b(11, "readStats", 8, true, w74.class, null), com.tencent.mm.protobuf.j.c(12, "consumeFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "tabType", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "tabTipsObjectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(15, "tabTipsObjectNonceId", 1, false, null), com.tencent.mm.protobuf.j.b(16, LoggingConstants.LOG_FILE_PREFIX, 8, true, u06.class, null), com.tencent.mm.protobuf.j.c(17, "partialExposedObjectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(18, "markUnreadObjectList", 8, true, js2.class, null), com.tencent.mm.protobuf.j.c(19, "cardBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(20, "specialRequestScene", 2, false, 0), com.tencent.mm.protobuf.j.c(21, "tabTipsUsername", 1, false, null), com.tencent.mm.protobuf.j.c(22, "tabTipsByPassInfo", 6, false, null), com.tencent.mm.protobuf.j.b(23, "liveStatus", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.c(24, "tab_tips_path", 1, false, null), com.tencent.mm.protobuf.j.c(25, "request_source", 2, false, 0), com.tencent.mm.protobuf.j.b(26, "finder_switch", 8, false, mp2.class, null), com.tencent.mm.protobuf.j.c(27, "guide_bar_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(28, "top_objects", 8, true, zo2.class, null), com.tencent.mm.protobuf.j.c(29, "enter_finder_probability", 2, false, 0), com.tencent.mm.protobuf.j.c(30, "h5_by_pass", 1, false, null), com.tencent.mm.protobuf.j.b(32, "comm_by_pass", 8, false, ct0.class, null), com.tencent.mm.protobuf.j.b(33, "scene_status", 8, false, xo2.class, null), com.tencent.mm.protobuf.j.b(34, "before_join_live_room_status", 8, false, jg1.class, null), com.tencent.mm.protobuf.j.b(36, "related_info", 8, false, ro2.class, null), com.tencent.mm.protobuf.j.b(37, "sub_tab", 8, false, bp2.class, null), com.tencent.mm.protobuf.j.b(38, "other_tab_read_stats", 8, true, w74.class, null), com.tencent.mm.protobuf.j.b(39, "cache_feeds", 8, true, fo2.class, null), com.tencent.mm.protobuf.j.b(40, "backup_request", 8, false, q26.class, null), com.tencent.mm.protobuf.j.c(41, "rerank_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(42, "location_generated_time", 2, false, 0), com.tencent.mm.protobuf.j.c(43, "client_control_flag", 3, false, new Long(0L))});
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

package wq4;

import com.google.android.gms.common.stats.LoggingConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes2.dex */
public class o41 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public o41() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(5, "tabType", 2, false, 0), com.tencent.mm.protobuf.j.c(6, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(7, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(8, "objectNonceId", 1, false, null), com.tencent.mm.protobuf.j.c(9, "firstObjectReason", 1, false, null), com.tencent.mm.protobuf.j.c(10, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(11, "reserver", 1, false, null), com.tencent.mm.protobuf.j.b(12, "sectionInfo", 8, false, hm2.class, null), com.tencent.mm.protobuf.j.b(13, "catetoryFilter", 8, false, sr0.class, null), com.tencent.mm.protobuf.j.c(14, "streamLastBuffer", 6, false, null), com.tencent.mm.protobuf.j.b(15, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.c(16, "fromUsername", 1, false, null), com.tencent.mm.protobuf.j.c(17, "toUsername", 1, false, null), com.tencent.mm.protobuf.j.b(18, "related_entrance_info", 8, false, n41.class, null), com.tencent.mm.protobuf.j.c(19, "fromSessionId", 1, false, null), com.tencent.mm.protobuf.j.c(20, "object_session_info", 6, false, null), com.tencent.mm.protobuf.j.b(21, "switch_column_info", 8, false, h56.class, null), com.tencent.mm.protobuf.j.b(22, "get_column_feed_info", 8, false, j43.class, null), com.tencent.mm.protobuf.j.b(23, LoggingConstants.LOG_FILE_PREFIX, 8, true, u06.class, null), com.tencent.mm.protobuf.j.b(24, "get_related_column_topic_info", 8, false, hd3.class, null), com.tencent.mm.protobuf.j.b(25, "live_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.b(26, "before_join_live_room_status", 8, false, jg1.class, null), com.tencent.mm.protobuf.j.c(27, "ring_tone_event_type", 2, false, 0), com.tencent.mm.protobuf.j.c(28, "related_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(29, "pull_type", 2, false, 0), com.tencent.mm.protobuf.j.b(30, "tab_tips_info", 8, false, s26.class, null), com.tencent.mm.protobuf.j.b(46, "comm_by_pass", 8, false, ct0.class, null), com.tencent.mm.protobuf.j.c(47, "prefetch_type", 2, false, 0), com.tencent.mm.protobuf.j.c(48, "collection_info", 6, false, null), com.tencent.mm.protobuf.j.c(49, "relatedlist_last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(50, "jump_info_by_pass_info", 1, false, null), com.tencent.mm.protobuf.j.b(51, "msg_info", 8, false, jd3.class, null), com.tencent.mm.protobuf.j.c(52, "next_object_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(53, "longvideo_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(54, "gmsg_id", 1, false, null), com.tencent.mm.protobuf.j.c(55, "client_control_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(56, "share_user_info", 8, false, xm2.class, null)});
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

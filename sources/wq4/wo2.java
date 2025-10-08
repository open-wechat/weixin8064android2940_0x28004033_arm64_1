package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public class wo2 extends com.tencent.mm.protobuf.e implements mo3 {
    public wo2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "object", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.c(3, "lastBuffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "history_head_wording", 1, false, null), com.tencent.mm.protobuf.j.c(5, "history_end_wording", 1, false, null), com.tencent.mm.protobuf.j.c(6, "ret_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "needClear", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "getHistoryNow", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "prefetch_last_feed_count", 2, false, 0), com.tencent.mm.protobuf.j.b(10, "preloadInfo", 8, false, ni2.class, null), com.tencent.mm.protobuf.j.b(11, "finderContactRecommend", 8, false, gu0.class, null), com.tencent.mm.protobuf.j.c(12, "forceChangePrefetchResult", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "liveObjects", 8, true, FinderObject.class, null), com.tencent.mm.protobuf.j.b(14, "finderTopicRecommends", 8, false, wr2.class, null), com.tencent.mm.protobuf.j.b(15, "finderCategoryRecommends", 8, false, tr0.class, null), com.tencent.mm.protobuf.j.c(16, "curLocation", 1, false, null), com.tencent.mm.protobuf.j.b(17, "sectionInfo", 8, false, hm2.class, null), com.tencent.mm.protobuf.j.b(18, "interval_conf", 8, false, po2.class, null), com.tencent.mm.protobuf.j.b(19, "layoutInfo", 8, false, lo2.class, null), com.tencent.mm.protobuf.j.c(20, "oob", 1, false, null), com.tencent.mm.protobuf.j.b(21, "live_preload_info", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.c(22, "debug_message", 6, false, null), com.tencent.mm.protobuf.j.c(23, "lbs_city_name", 1, false, null), com.tencent.mm.protobuf.j.c(24, "continue_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(25, "tips_show_info", 8, false, yo2.class, null), com.tencent.mm.protobuf.j.c(26, "flow_card_prefetch_last_feed_count", 2, false, 0), com.tencent.mm.protobuf.j.b(27, "recommend_tips", 8, false, qo2.class, null), com.tencent.mm.protobuf.j.b(28, "related_recommend_tips", 8, false, vk2.class, null), com.tencent.mm.protobuf.j.b(29, "often_read_bar", 8, false, oo2.class, null), com.tencent.mm.protobuf.j.b(30, "backup_info", 8, false, o26.class, null), com.tencent.mm.protobuf.j.b(31, "stream_ext_context", 8, false, r26.class, null), com.tencent.mm.protobuf.j.b(32, "listen_info", 8, false, mo2.class, null)});
        this.__printBytes = true;
    }

    @Override // wq4.mo3
    public final kd getBaseResponse() {
        return (kd) getCustom(0);
    }

    @Override // wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        set(0, kdVar);
        return this;
    }
}

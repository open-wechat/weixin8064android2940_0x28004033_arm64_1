package wq4;

/* loaded from: classes2.dex */
public class s71 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public s71() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "last_buffer", 6, false, null), com.tencent.mm.protobuf.j.c(4, "longitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.c(5, "latitude", 5, false, fValueOf), com.tencent.mm.protobuf.j.b(6, "status", 8, false, is0.class, null), com.tencent.mm.protobuf.j.b(7, "live_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.c(8, "pull_type", 2, false, 0), com.tencent.mm.protobuf.j.b(9, "finder_switch", 8, false, mp2.class, null), com.tencent.mm.protobuf.j.b(10, "read_stats", 8, true, w74.class, null), com.tencent.mm.protobuf.j.b(11, "mark_unread_object_list", 8, true, js2.class, null), com.tencent.mm.protobuf.j.b(12, "tab_list", 8, false, i52.class, null), com.tencent.mm.protobuf.j.c(13, "from_scene", 2, false, 0), com.tencent.mm.protobuf.j.b(14, "lbs_tab_tips_info", 8, false, y71.class, null), com.tencent.mm.protobuf.j.c(15, "isFreqControl", 2, false, 0), com.tencent.mm.protobuf.j.b(16, "pressure_ctrl", 8, false, si2.class, null), com.tencent.mm.protobuf.j.c(17, "by_pass", 1, false, null), com.tencent.mm.protobuf.j.c(18, "only_follow_feed", 2, false, 0), com.tencent.mm.protobuf.j.c(19, "related_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(20, "before_join_live_room_status", 8, false, jg1.class, null), com.tencent.mm.protobuf.j.c(21, "need_banner_card_style", 2, false, 0), com.tencent.mm.protobuf.j.c(22, "jump_navlive_buffer_encode", 1, false, null)});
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

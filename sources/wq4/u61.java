package wq4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class u61 extends com.tencent.mm.protobuf.e implements lo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public u61() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finderBasereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "liveId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(4, "liveCookies", 6, false, null), com.tencent.mm.protobuf.j.c(5, "objectId", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(6, "finderUsername", 1, false, null), com.tencent.mm.protobuf.j.c(7, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(8, "live_pk_id", 1, false, null), com.tencent.mm.protobuf.j.c(9, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(10, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.c(11, "join_type", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "share_username", 1, false, null), com.tencent.mm.protobuf.j.c(13, "from_scene", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "ref_object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(15, "joinlive_tab_tips_info", 8, false, x61.class, null), com.tencent.mm.protobuf.j.c(16, "live_sei", 6, false, null), com.tencent.mm.protobuf.j.c(17, "ec_source", 1, false, null), com.tencent.mm.protobuf.j.b(18, "before_join_live_room_status", 8, false, jg1.class, null), com.tencent.mm.protobuf.j.b(19, "box", 8, false, kg1.class, null), com.tencent.mm.protobuf.j.b(20, "live_report_base_info", 8, false, a02.class, null), com.tencent.mm.protobuf.j.b(21, "client_status", 8, false, lh1.class, null), com.tencent.mm.protobuf.j.c(23, "is_keep_alive_req", 2, false, 0), com.tencent.mm.protobuf.j.c(24, "ux_info", 6, false, null), com.tencent.mm.protobuf.j.b(25, "dynamic_card_version", 8, false, pi1.class, null), com.tencent.mm.protobuf.j.c(26, "finder_forward_source", 1, false, null), com.tencent.mm.protobuf.j.c(27, "src_url", 1, false, null), com.tencent.mm.protobuf.j.b(29, "feeds_preview_live_multi_style_info", 8, false, zm0.class, null), com.tencent.mm.protobuf.j.c(30, "only_plus_uv", 7, false, bool), com.tencent.mm.protobuf.j.c(31, "joinlive_with_personal_column_id", 1, false, null), com.tencent.mm.protobuf.j.c(32, "func_msg_report_ext_info", 1, false, null), com.tencent.mm.protobuf.j.c(33, "need_check_auto_swipe", 7, false, bool), com.tencent.mm.protobuf.j.c(34, "qrcode_url", 1, false, null), com.tencent.mm.protobuf.j.c(38, "out_room_realname_like_info", 6, false, null)});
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

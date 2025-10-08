package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class a21 extends com.tencent.mm.protobuf.e implements mo3 {
    public a21() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "liveInfo", 8, false, jp1.class, null), com.tencent.mm.protobuf.j.c(3, "liveNewFansNum", 2, false, 0), com.tencent.mm.protobuf.j.c(4, "refreshInterval", 2, false, 0), com.tencent.mm.protobuf.j.c(5, "recommend_reason", 1, false, null), com.tencent.mm.protobuf.j.c(6, "biz_live_new_fans_num", 2, false, 0), com.tencent.mm.protobuf.j.b(7, "promoting_item", 8, false, zy3.class, null), com.tencent.mm.protobuf.j.b(8, "live_suggestion_jump", 8, true, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(9, "abnormal_close_page", 8, false, h81.class, null), com.tencent.mm.protobuf.j.b(10, "live_cover", 8, false, qx3.class, null), com.tencent.mm.protobuf.j.c(11, "description", 1, false, null), com.tencent.mm.protobuf.j.c(12, "list_show_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(13, "live_data_details_jump", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.c(14, "show_flag_list", 2, true, 0), com.tencent.mm.protobuf.j.c(15, "replay_privilege", 2, false, 0), com.tencent.mm.protobuf.j.b(17, "live_cover_imgs", 8, true, hp1.class, null), com.tencent.mm.protobuf.j.b(18, "live_loyalty_card_jump", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(19, "preview_joinlive_control_info", 8, false, xy3.class, null), com.tencent.mm.protobuf.j.c(20, "object_id", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(21, "object_nonce_id", 1, false, null), com.tencent.mm.protobuf.j.c(22, "session_buffer", 1, false, null), com.tencent.mm.protobuf.j.b(23, "close_page_control_info", 8, false, nx3.class, null), com.tencent.mm.protobuf.j.b(24, "close_page_activity_banner", 8, true, ky1.class, null), com.tencent.mm.protobuf.j.c(25, "live_data_details_jump_wording", 1, false, null), com.tencent.mm.protobuf.j.b(26, "creator_center_entrance", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.c(27, "auto_play_control_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(28, "disable_share_card_expose", 7, false, Boolean.FALSE), com.tencent.mm.protobuf.j.b(29, "notify_more_live", 8, false, sc2.class, null), com.tencent.mm.protobuf.j.b(30, "jump_nav_info", 8, false, v22.class, null), com.tencent.mm.protobuf.j.b(32, "notification_dynamic_display_info", 8, false, vy3.class, null), com.tencent.mm.protobuf.j.b(33, "anchor_info", 8, false, gy3.class, null), com.tencent.mm.protobuf.j.b(34, "anchor_quest_entrance", 8, false, pa1.class, null), com.tencent.mm.protobuf.j.c(35, "share_page_status", 2, false, 0), com.tencent.mm.protobuf.j.c(36, "audience_end_page_control", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(37, "generate_replay_page_display_info", 1, false, null), com.tencent.mm.protobuf.j.b(38, "backup_feeds_on_impression", 8, false, f32.class, null), com.tencent.mm.protobuf.j.b(41, "auto_gen_replay_option", 8, false, nf1.class, null)});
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

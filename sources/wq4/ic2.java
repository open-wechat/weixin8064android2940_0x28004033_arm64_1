package wq4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class ic2 extends com.tencent.mm.protobuf.e implements mo3 {
    public ic2() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.c(2, "main_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(4, "no_post_privilege_title", 1, false, null), com.tencent.mm.protobuf.j.c(5, "no_post_privilege_desc", 1, false, null), com.tencent.mm.protobuf.j.c(6, "signature_max_length", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "nickname_min_length", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "nickname_max_length", 2, false, 0), com.tencent.mm.protobuf.j.c(9, "action_type", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "liked_total_count", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "fav_total_count", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "foreign_user_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "user_no_finder", 2, false, 0), com.tencent.mm.protobuf.j.c(15, "purchased_total_count", 2, false, 0), com.tencent.mm.protobuf.j.b(16, "game_live_switch_info", 8, false, ay2.class, null), com.tencent.mm.protobuf.j.b(17, "privacy_setting", 8, false, ti2.class, null), com.tencent.mm.protobuf.j.b(18, "alias_info", 8, true, k91.class, null), com.tencent.mm.protobuf.j.c(19, "current_alias_role_type", 2, false, 0), com.tencent.mm.protobuf.j.c(20, "next_alias_mod_available_time", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(21, "action_wording", 8, false, sy4.class, null), com.tencent.mm.protobuf.j.c(22, "user_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(30, "finder_list", 8, true, tz4.class, null), com.tencent.mm.protobuf.j.c(32, "show_in_wx_finder_username", 1, false, null), com.tencent.mm.protobuf.j.c(33, "cur_finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(35, "unauth_finder_list", 8, true, yd6.class, null), com.tencent.mm.protobuf.j.b(36, "related_wx_acct_info", 8, false, xb5.class, null), com.tencent.mm.protobuf.j.c(37, "multi_finder_create_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(38, "is_order_show", 2, false, 0), com.tencent.mm.protobuf.j.b(39, "operate_finder_user_list", 8, true, tz4.class, null), com.tencent.mm.protobuf.j.c(40, "follow_total_count", 2, false, 0), com.tencent.mm.protobuf.j.c(41, "membercard_total_count", 2, false, 0), com.tencent.mm.protobuf.j.c(42, "last_feed_promotion_ts", 2, false, 0), com.tencent.mm.protobuf.j.b(43, "live_personal_center_info", 8, false, ew1.class, null), com.tencent.mm.protobuf.j.b(44, "order_app_info", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.c(45, "course_total_count", 2, false, 0), com.tencent.mm.protobuf.j.b(46, "play_history_settings", 8, false, mw4.class, null), com.tencent.mm.protobuf.j.c(47, "paid_collection_total_count", 2, false, 0), com.tencent.mm.protobuf.j.c(48, "purchase_mic_total_count", 2, false, 0), com.tencent.mm.protobuf.j.b(49, "purchase_mic_record_entrance", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(50, "prepare_realname_info", 8, false, uz4.class, null), com.tencent.mm.protobuf.j.b(51, "recommend_personalized_config", 8, false, g95.class, null)});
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

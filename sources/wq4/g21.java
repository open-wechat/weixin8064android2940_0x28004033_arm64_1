package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class g21 extends com.tencent.mm.protobuf.e implements mo3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public g21() {
        Boolean bool = Boolean.FALSE;
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseResponse", 8, false, kd.class, null), com.tencent.mm.protobuf.j.b(2, "contacts", 8, true, FinderContact.class, null), com.tencent.mm.protobuf.j.b(3, "msgList", 8, true, ku1.class, null), com.tencent.mm.protobuf.j.b(4, "liveInfo", 8, false, jp1.class, null), com.tencent.mm.protobuf.j.c(5, "liveCookies", 6, false, null), com.tencent.mm.protobuf.j.c(6, "curOnlineCount", 2, false, 0), com.tencent.mm.protobuf.j.c(7, "liveInfoEnableFlag", 2, false, 0), com.tencent.mm.protobuf.j.c(8, "liveCloseFlag", 2, false, 0), com.tencent.mm.protobuf.j.b(9, "live_mic_info", 8, false, ns1.class, null), com.tencent.mm.protobuf.j.c(10, "live_mic_info_enable_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "pk_close_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(12, "live_ext_flag", 2, false, 0), com.tencent.mm.protobuf.j.b(13, "livePreloadInfo", 8, false, sw1.class, null), com.tencent.mm.protobuf.j.c(14, "cur_participant_count", 2, false, 0), com.tencent.mm.protobuf.j.b(15, "app_msg_list", 8, true, xa1.class, null), com.tencent.mm.protobuf.j.b(16, "templateInfoList", 8, true, l52.class, null), com.tencent.mm.protobuf.j.b(17, "badge_info", 8, false, tf1.class, null), com.tencent.mm.protobuf.j.c(18, "next_retry_interval", 2, false, 0), com.tencent.mm.protobuf.j.c(19, "cur_like_cnt", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.b(20, "badge_infos", 8, true, tf1.class, null), com.tencent.mm.protobuf.j.b(21, "live_game_data", 8, false, dk1.class, null), com.tencent.mm.protobuf.j.b(22, "client_config", 8, false, py3.class, null), com.tencent.mm.protobuf.j.c(23, "is_history_msg", 2, false, 0), com.tencent.mm.protobuf.j.c(24, "enable_extra_sync_cmds", 2, true, 0), com.tencent.mm.protobuf.j.c(25, "notify_extra_sync_cmds", 2, true, 0), com.tencent.mm.protobuf.j.c(26, "disable_extra_sync_cmds", 2, true, 0), com.tencent.mm.protobuf.j.c(27, "backend_anchor_status_flag", 3, false, new Long(0L)), com.tencent.mm.protobuf.j.c(28, "is_fan_club_member", 7, false, bool), com.tencent.mm.protobuf.j.b(29, "fan_club_info", 8, false, oj1.class, null), com.tencent.mm.protobuf.j.b(33, "event_info", 8, false, bf1.class, null), com.tencent.mm.protobuf.j.b(34, "live_intercom_info", 8, false, hy3.class, null), com.tencent.mm.protobuf.j.b(36, "promote_ext_info", 8, false, ix1.class, null), com.tencent.mm.protobuf.j.b(37, "cheer_info", 8, false, ih1.class, null), com.tencent.mm.protobuf.j.b(38, "live_ext_flag_info", 8, false, ej1.class, null), com.tencent.mm.protobuf.j.c(39, "live_close_page_delay_ms", 2, false, 0), com.tencent.mm.protobuf.j.c(41, "is_fan_club_super_fans", 7, false, bool), com.tencent.mm.protobuf.j.b(42, "on_quality_change_info", 8, false, bn4.class, null), com.tencent.mm.protobuf.j.b(43, "mode_info", 8, false, hu1.class, null), com.tencent.mm.protobuf.j.b(44, "realname_like_bubble_info", 8, false, uy1.class, null), com.tencent.mm.protobuf.j.c(45, "get_live_online_member_buf", 6, false, null), com.tencent.mm.protobuf.j.c(47, "ktv_player_count", 2, false, 0), com.tencent.mm.protobuf.j.b(48, "notice_bubble_info", 8, false, ov1.class, null), com.tencent.mm.protobuf.j.b(49, "anchor_contact", 8, false, th1.class, null), com.tencent.mm.protobuf.j.c(50, "is_never_join_fanclub", 7, false, bool), com.tencent.mm.protobuf.j.b(51, "live_bubble_info", 8, false, ng1.class, null), com.tencent.mm.protobuf.j.b(52, "play_together_icon_jump_info", 8, false, FinderJumpInfo.class, null), com.tencent.mm.protobuf.j.b(53, "backend_sei_info", 8, false, qf1.class, null), com.tencent.mm.protobuf.j.b(54, oa.b.LOCATION, 8, false, a72.class, null), com.tencent.mm.protobuf.j.c(55, "cur_forward_count", 3, false, new Long(0L))});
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

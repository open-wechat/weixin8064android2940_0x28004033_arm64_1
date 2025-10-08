package wq4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class xu0 extends com.tencent.mm.protobuf.e implements lo3 {
    public xu0() {
        super(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.b(1, "BaseRequest", 8, false, jd.class, null), com.tencent.mm.protobuf.j.b(2, "finder_basereq", 8, false, rq0.class, null), com.tencent.mm.protobuf.j.c(3, "finder_username", 1, false, null), com.tencent.mm.protobuf.j.b(4, "cover_img", 8, false, FinderMedia.class, null), com.tencent.mm.protobuf.j.c(5, "description", 1, false, null), com.tencent.mm.protobuf.j.b(6, oa.b.LOCATION, 8, false, a72.class, null), com.tencent.mm.protobuf.j.c(7, "livegame_auth_ticket", 1, false, null), com.tencent.mm.protobuf.j.c(8, ConstantsKinda.INTENT_LITEAPP_APPID, 1, false, null), com.tencent.mm.protobuf.j.c(9, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2, false, 0), com.tencent.mm.protobuf.j.c(10, "visibility_mode", 2, false, 0), com.tencent.mm.protobuf.j.c(11, "visibility_file_id_list", 1, true, null), com.tencent.mm.protobuf.j.c(12, "anchor_status_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(13, "join_team_up_setting", 2, false, 0), com.tencent.mm.protobuf.j.c(14, "visible_chatroom_id_list", 1, true, null), com.tencent.mm.protobuf.j.c(15, "visible_username_list", 1, true, null), com.tencent.mm.protobuf.j.b(16, "payment_setting", 8, false, jy2.class, null), com.tencent.mm.protobuf.j.b(17, "shortcut_wording_setting", 8, false, ra2.class, null), com.tencent.mm.protobuf.j.c(18, "redpacket_refer_chatroom_id_list", 1, true, null), com.tencent.mm.protobuf.j.c(19, "anchor_switch_flag", 2, false, 0), com.tencent.mm.protobuf.j.c(20, "spam_check_info", 6, false, null), com.tencent.mm.protobuf.j.c(21, "acknowledge_spam_msg", 2, false, 0), com.tencent.mm.protobuf.j.c(22, "live_entrance_type", 2, false, 0), com.tencent.mm.protobuf.j.c(23, "platform_id", 2, false, 0), com.tencent.mm.protobuf.j.c(24, "game_user_id", 1, false, null), com.tencent.mm.protobuf.j.c(26, "live_mode", 2, false, 0), com.tencent.mm.protobuf.j.b(27, "special_gift_setting", 8, false, ly2.class, null)});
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

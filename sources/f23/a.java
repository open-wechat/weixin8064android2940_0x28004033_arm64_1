package f23;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.x5;
import gl.m7;
import ht4.e0;
import java.nio.charset.StandardCharsets;
import wq4.ct3;
import wq4.la5;
import wq4.u37;

/* loaded from: classes10.dex */
public class a extends m7 {
    public static final e0 J1 = m7.initAutoDBInfo(a.class);

    public static la5 y0(a aVar) {
        la5 la5Var = new la5();
        la5Var.f403890d = aVar.field_title;
        la5Var.f403893g = aVar.field_description;
        la5Var.f403894h = aVar.field_corp_name;
        la5Var.f403899p = aVar.field_action_app_nickname;
        la5Var.f403898o = aVar.field_action_app_username;
        la5Var.f403903t = aVar.field_action_emotion_designer_uin;
        la5Var.f403896m = aVar.field_action_type;
        la5Var.f403897n = aVar.field_action_url;
        la5Var.f403891e = aVar.field_logo_url;
        la5Var.f403892f = aVar.field_logo_md5;
        la5Var.f403906w = aVar.field_action_jump_text;
        la5Var.f403908y = aVar.field_joint_label_text;
        la5Var.f403907x = aVar.field_same_receive_link;
        la5Var.f403909z = aVar.field_action_before_jump_text;
        la5Var.A = aVar.field_action_normal_icon_url;
        la5Var.B = aVar.field_action_dark_icon_url;
        la5Var.f403900q = aVar.field_packet_id;
        la5Var.G = aVar.field_subtype_id;
        u37 u37Var = new u37();
        la5Var.D = u37Var;
        u37Var.f411287d = aVar.field_wxapp_info_app_name;
        u37Var.f411288e = aVar.field_wxapp_info_app_path;
        u37Var.f411289f = aVar.field_wxapp_info_wording;
        u37Var.f411290g = aVar.field_wxapp_info_icon_url;
        ct3 ct3Var = new ct3();
        la5Var.E = ct3Var;
        ct3Var.f396754d = aVar.field_outer_jump_action_type;
        ct3Var.f396755e = aVar.field_outer_jump_action_jump_text;
        ct3Var.f396756f = aVar.field_outer_jump_action_app_username;
        ct3Var.f396757g = aVar.field_outer_jump_action_jump_newlife;
        if (x8.K0(aVar.field_ecs_jump_info_str)) {
            la5Var.F = null;
        } else {
            x5 x5Var = new x5();
            la5Var.F = x5Var;
            try {
                x5Var.parseFrom(aVar.field_ecs_jump_info_str.getBytes(StandardCharsets.ISO_8859_1));
                m2.j("MicroMsg.LocalRedPacketStoryInfo", "[convertToData] ecs_jump_info success", null);
            } catch (Exception e16) {
                la5Var.F = null;
                m2.e("MicroMsg.LocalRedPacketStoryInfo", "[convertToData] ecs_jump_info fail: %s", e16.getLocalizedMessage());
            }
        }
        return la5Var;
    }

    @Override // gl.m7, ht4.f0
    public e0 getDBInfo() {
        return J1;
    }
}

package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class q1 {

    /* renamed from: a, reason: collision with root package name */
    public static q1 f131989a;

    public final void a(Map map, e1 e1Var) {
        e1Var.V1 = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_red_dot_type"), -1) > -1;
        String str = (String) map.get(".sysmsg.gamecenter.entrance.entrance_icon_url");
        if (str == null) {
            str = "";
        }
        e1Var.W1.f131976b = str;
        if (x8.K0((String) map.get(".sysmsg.gamecenter.msg_bubble_info.bubble_icon_url")) && x8.K0((String) map.get(".sysmsg.gamecenter.msg_bubble_info.bubble_desc"))) {
            e1Var.X1 = false;
        } else {
            e1Var.X1 = true;
        }
    }

    public final float b(List list, float f16, float f17) {
        float f18;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                f18 = 1.0f;
                break;
            }
            i0 i0Var = (i0) it.next();
            if (i0Var.f131899b <= f16 && i0Var.f131898a > f16) {
                f18 = i0Var.f131900c;
                break;
            }
        }
        return f18 * f17;
    }

    public final List c(String str, Map map) {
        String str2;
        ArrayList arrayList = new ArrayList();
        String str3 = str + ".arg_list";
        int i16 = 0;
        while (true) {
            if (i16 == 0) {
                str2 = str3;
            } else {
                str2 = str3 + i16;
            }
            if (!map.containsKey(str2)) {
                return arrayList;
            }
            i16++;
            i0 i0Var = new i0();
            i0Var.f131898a = x8.O((String) map.get(str2 + ".up_bound"), 0);
            i0Var.f131899b = x8.O((String) map.get(str2 + ".low_bound"), 0);
            i0Var.f131900c = x8.O((String) map.get(str2 + ".arg_value"), 1);
            arrayList.add(i0Var);
        }
    }

    public final List d(String str, Map map) {
        String str2;
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            if (i16 == 0) {
                str2 = str;
            } else {
                str2 = str + i16;
            }
            if (!map.containsKey(str2)) {
                return arrayList;
            }
            i16++;
            String str3 = (String) map.get(str2 + ".$pkg_id");
            if (!x8.K0(str3)) {
                arrayList.add(str3);
            }
        }
    }

    public final void e(Map map, e1 e1Var) {
        o0 o0Var = e1Var.f131867z2;
        String str = (String) map.get(".sysmsg.gamecenter.banner.$banner_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        o0Var.f131954a = str;
        o0 o0Var2 = e1Var.f131867z2;
        ((ArrayList) o0Var2.f131955b).clear();
        ((ArrayList) o0Var2.f131955b).addAll(d(".sysmsg.gamecenter.banner.load_with_wepkg.wepkg", map));
    }

    public final void f(Map map, e1 e1Var) {
        e1Var.W1.f131975a = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_red_dot_type"), -1);
        String str = (String) map.get(".sysmsg.gamecenter.entrance.entrance_icon_url");
        if (str == null) {
            str = "";
        }
        q0 q0Var = e1Var.W1;
        q0Var.f131976b = str;
        String str2 = (String) map.get(".sysmsg.gamecenter.entrance.entrance_text");
        if (str2 == null) {
            str2 = "";
        }
        q0Var.f131977c = str2;
        String str3 = (String) map.get(".sysmsg.gamecenter.entrance.jump_liveinfo_json");
        if (str3 == null) {
            str3 = "";
        }
        q0Var.f131980f = str3;
        String str4 = (String) map.get(".sysmsg.gamecenter.entrance.click_open_url");
        if (str4 == null) {
            str4 = "";
        }
        q0Var.f131981g = str4;
        boolean zOptBoolean = false;
        q0Var.f131982h = x8.O((String) map.get(".sysmsg.gamecenter.entrance.click_open_type"), 0);
        q0Var.f131983i = x8.O((String) map.get(".sysmsg.gamecenter.entrance.icon_type"), 2);
        String str5 = (String) map.get(".sysmsg.gamecenter.entrance.colored_text");
        if (str5 == null) {
            str5 = "";
        }
        q0Var.f131978d = str5;
        String str6 = (String) map.get(".sysmsg.gamecenter.entrance.outer_colored_text");
        if (str6 == null) {
            str6 = "";
        }
        q0Var.f131979e = str6;
        q0Var.f131984j = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_icon_width"), 0) / 2;
        q0Var.f131985k = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_icon_height"), 0) / 2;
        q0Var.f131986l = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_icon_rounded_corner"), 0) == 1;
        q0Var.f131987m = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_show_control.basic_type"), -1);
        q0Var.f131988n = x8.O((String) map.get(".sysmsg.gamecenter.entrance.entrance_show_control.ignore_local_control"), 0) == 1;
        try {
            zOptBoolean = new JSONObject(((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).da(iw1.d0.clicfg_game_center_friends_ui_reddot_special_android, "")).optBoolean("gamecenter");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("GameABConfig", e16.getMessage(), null);
        }
        if (!zOptBoolean || x8.K0(q0Var.f131979e)) {
            return;
        }
        q0Var.f131975a = 6;
    }

    public final void g(Map map, e1 e1Var) {
        l0 l0Var = e1Var.G2;
        String str = (String) map.get(".sysmsg.gamecenter.extra_data.preload");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        l0Var.f131922a = ym5.k.g(str);
        l0 l0Var2 = e1Var.G2;
        if (x8.K0(l0Var2.f131922a) || l0Var2.f131922a.getBytes().length <= 204800) {
            return;
        }
        l0Var2.f131922a = "";
    }

    public final void h(Map map, e1 e1Var) {
        h0 h0Var = e1Var.f131850i2;
        String str = (String) map.get(".sysmsg.gamecenter.float_layer.open_url");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        h0Var.f131888a = str;
        boolean z17 = x8.O((String) map.get(".sysmsg.gamecenter.float_layer.full_screen"), 0) == 1;
        h0 h0Var2 = e1Var.f131850i2;
        h0Var2.f131889b = z17;
        h0Var2.f131890c = x8.O((String) map.get(".sysmsg.gamecenter.float_layer.orientation"), 0);
        h0Var2.f131891d = x8.O((String) map.get(".sysmsg.gamecenter.float_layer.is_transparent"), 0) == 1;
        ((ArrayList) h0Var2.f131892e).clear();
        ((ArrayList) h0Var2.f131892e).addAll(d(".sysmsg.gamecenter.float_layer.load_with_wepkg.wepkg", map));
    }

    public final void i(Map map, e1 e1Var) {
        e1Var.E2.f131938a = x8.O((String) map.get(".sysmsg.gamecenter.gamelife.replace_notice"), 0) == 1;
        Object obj = map.get(".sysmsg.gamecenter.gamelife.chatmsg");
        n0 n0Var = e1Var.E2;
        if (obj != null) {
            n0Var.getClass();
        } else {
            n0Var.getClass();
        }
        g0 g0Var = n0Var.f131939b;
        String str = (String) map.get(".sysmsg.gamecenter.gamelife.chatroom.top_chatroom_name");
        if (str == null) {
            str = "";
        }
        g0Var.f131881a = str;
        g0 g0Var2 = n0Var.f131939b;
        String str2 = (String) map.get(".sysmsg.gamecenter.gamelife.chatroom.entrance_open_chatroom_name");
        g0Var2.f131882b = str2 != null ? str2 : "";
    }

    public final void j(Map map, e1 e1Var) {
        y0 y0Var = e1Var.F2;
        String str = (String) map.get(".sysmsg.gamecenter.tab_info.default_key");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        y0Var.f132098a = str;
        String str2 = (String) map.get(".sysmsg.gamecenter.tab_info.red_dot.key");
        String str3 = str2 != null ? str2 : "";
        y0 y0Var2 = e1Var.F2;
        y0Var2.f132099b = str3;
        if (x8.K0(y0Var2.f132099b)) {
            return;
        }
        y0Var2.f132100c = e1Var.field_createTime + x8.U((String) map.get(".sysmsg.gamecenter.tab_info.red_dot.expire_time"), 86400L);
    }

    public final void k(Map map, e1 e1Var) {
        z0 z0Var = e1Var.D2;
        String str = (String) map.get(".sysmsg.gamecenter.msg_center_v2.$jump_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        z0Var.f132107a = str;
        int iO = x8.O((String) map.get(".sysmsg.gamecenter.msg_center_v2.show_type"), 0);
        z0 z0Var2 = e1Var.D2;
        z0Var2.f132108b = iO;
        z0Var2.f132109c = x8.O((String) map.get(".sysmsg.gamecenter.msg_center_v2.not_in_msg_center"), 0);
        String str2 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.sender_icon");
        if (str2 == null) {
            str2 = "";
        }
        z0Var2.f132110d = str2;
        String str3 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.sender_name");
        if (str3 == null) {
            str3 = "";
        }
        z0Var2.f132111e = str3;
        String str4 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.$jump_id");
        if (str4 == null) {
            str4 = "";
        }
        z0Var2.f132112f = str4;
        String str5 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.remark");
        if (str5 == null) {
            str5 = "";
        }
        z0Var2.f132113g = str5;
        z0Var2.f132114h.f131797a = x8.O((String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.remark_style.remark_type"), 0);
        b1 b1Var = z0Var2.f132114h;
        String str6 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.remark_style.text_color");
        if (str6 == null) {
            str6 = "";
        }
        b1Var.f131798b = str6;
        b1 b1Var2 = z0Var2.f132114h;
        String str7 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.msg_sender.remark_style.background_color");
        if (str7 == null) {
            str7 = "";
        }
        b1Var2.f131799c = str7;
        String str8 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.notify_msg_content.content_pic");
        if (str8 == null) {
            str8 = "";
        }
        z0Var2.f132115i = str8;
        String str9 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.notify_msg_content.first_line_text");
        if (str9 == null) {
            str9 = "";
        }
        z0Var2.f132116j = str9;
        String str10 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.notify_msg_content.second_line_text");
        if (str10 == null) {
            str10 = "";
        }
        z0Var2.f132117k = str10;
        String str11 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.merge_id");
        if (str11 == null) {
            str11 = "";
        }
        z0Var2.f132118l = str11;
        z0Var2.f132119m = x8.O((String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.merge_count"), 0);
        String str12 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.body_text");
        if (str12 == null) {
            str12 = "";
        }
        z0Var2.f132120n = str12;
        String str13 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.action_desc");
        if (str13 == null) {
            str13 = "";
        }
        z0Var2.f132126t = str13;
        String str14 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.action_text");
        if (str14 == null) {
            str14 = "";
        }
        z0Var2.f132127u = str14;
        String str15 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.quick_response_content_id");
        if (str15 == null) {
            str15 = "";
        }
        z0Var2.f132129w = str15;
        String str16 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.quota_text");
        if (str16 == null) {
            str16 = "";
        }
        z0Var2.f132128v = str16;
        z0Var2.f132130x = x8.O((String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.support_quick_response_flag"), 0);
        String str17 = (String) map.get(".sysmsg.gamecenter.msg_center.second_line.second_line_content");
        if (str17 == null) {
            str17 = "";
        }
        z0Var2.f132121o = str17;
        String str18 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.right_pic");
        if (str18 == null) {
            str18 = "";
        }
        z0Var2.f132122p = str18;
        String str19 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.right_text");
        if (str19 == null) {
            str19 = "";
        }
        z0Var2.f132123q = str19;
        String str20 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.source_name");
        if (str20 == null) {
            str20 = "";
        }
        z0Var2.f132124r = str20;
        String str21 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.related_id");
        if (str21 == null) {
            str21 = "";
        }
        z0Var2.f132125s = str21;
        String str22 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.$merge_jump_id");
        if (str22 == null) {
            str22 = "";
        }
        z0Var2.f132132z = str22;
        String str23 = (String) map.get(".sysmsg.gamecenter.msg_center_v2.interactive_msg_content.$comment_jump_id");
        z0Var2.f132131y = str23 != null ? str23 : "";
    }

    public final void l(Map map, e1 e1Var) {
        if (e1Var == null || map == null) {
            return;
        }
        int iO = x8.O((String) map.get(".sysmsg.gamecenter.exposure_strategy.exposure_count"), 4);
        k0 k0Var = e1Var.H2;
        k0Var.f131913a = iO;
        ((ArrayList) k0Var.f131914b.f131908a).clear();
        ((ArrayList) k0Var.f131914b.f131908a).addAll(c(".sysmsg.gamecenter.exposure_strategy.wifi_strategy", map));
        k0Var.f131914b.f131909b = x8.O((String) map.get(".sysmsg.gamecenter.exposure_strategy.wifi_strategy.enabled"), 0) == 1;
        ((ArrayList) k0Var.f131915c.f131908a).clear();
        ((ArrayList) k0Var.f131915c.f131908a).addAll(c(".sysmsg.gamecenter.exposure_strategy.expire_time_strategy", map));
        k0Var.f131915c.f131909b = x8.O((String) map.get(".sysmsg.gamecenter.exposure_strategy.expire_time_strategy.enabled"), 0) == 1;
        ((ArrayList) k0Var.f131916d.f131908a).clear();
        ((ArrayList) k0Var.f131916d.f131908a).addAll(c(".sysmsg.gamecenter.exposure_strategy.battery_strategy", map));
        k0Var.f131916d.f131909b = x8.O((String) map.get(".sysmsg.gamecenter.exposure_strategy.battery_strategy.enabled"), 0) == 1;
        List list = e1Var.I2;
        ((ArrayList) list).clear();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            String str = ".sysmsg.gamecenter.exposure_strategy.history_message_list";
            if (i16 != 0) {
                str = ".sysmsg.gamecenter.exposure_strategy.history_message_list" + i16;
            }
            if (!map.containsKey(str)) {
                break;
            }
            i16++;
            m0 m0Var = new m0();
            String str2 = (String) map.get(str + ".msg_id");
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            m0Var.f131931a = str2;
            m0Var.f131932b = x8.K((String) map.get(str + ".click_score"), 0.5f);
            arrayList.add(m0Var);
        }
        ((ArrayList) list).addAll(arrayList);
        float fB = e1Var.field_clickScore;
        if (k0Var.f131914b.f131909b) {
            fB = b(k0Var.f131914b.f131908a, w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a) ? 1.0f : 0.0f, fB);
        }
        j0 j0Var = k0Var.f131916d;
        if (j0Var.f131909b) {
            fB = b(j0Var.f131908a, wg.t.k().c().b(), fB);
        }
        j0 j0Var2 = k0Var.f131915c;
        if (j0Var2.f131909b) {
            fB = b(j0Var2.f131908a, (e1Var.field_expireTime - x8.i1()) / 3600.0f, fB);
        }
        e1Var.Q2 = fB;
        e1Var.R2 = x8.O((String) map.get(".sysmsg.gamecenter.exposure_strategy.ignore_exceed_exposure"), 0) == 1;
    }

    public final void m(Map map, e1 e1Var) {
        x0 x0Var = e1Var.J2;
        if (x0Var == null) {
            return;
        }
        String str = (String) map.get(".sysmsg.gamecenter.verify_info.signature");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        x0Var.f132074a = str;
        String str2 = (String) map.get(".sysmsg.gamecenter.verify_info.nonce");
        if (str2 == null) {
            str2 = "";
        }
        x0 x0Var2 = e1Var.J2;
        x0Var2.f132075b = str2;
        String str3 = (String) map.get(".sysmsg.gamecenter.verify_info.timestamp");
        x0Var2.f132076c = str3 != null ? str3 : "";
        x0Var2.f132077d = x8.O((String) map.get(".sysmsg.gamecenter.verify_info.version"), 0);
    }

    public final void n(Map map, e1 e1Var) {
        e1Var.L2 = x8.O((String) map.get(".sysmsg.gamecenter.report.msg_subtype"), 0);
        String str = (String) map.get(".sysmsg.gamecenter.report.noticeid");
        if (str == null) {
            str = "";
        }
        e1Var.M2 = str;
        String str2 = (String) map.get(".sysmsg.gamecenter.report.ext_data");
        if (str2 == null) {
            str2 = "";
        }
        e1Var.N2 = str2;
        String str3 = (String) map.get(".sysmsg.gamecenter.report.business_data");
        if (str3 == null) {
            str3 = "";
        }
        e1Var.O2 = str3;
        if (x8.K0(e1Var.N2)) {
            return;
        }
        try {
            e1Var.field_contentId = new JSONObject(e1Var.N2).optString("content_id", "");
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameNewMessageParser", e16, "gamelog.srv_msg, parser, parseReportInfo, gameMsgId:%s", e1Var.field_gameMsgId);
        }
    }
}

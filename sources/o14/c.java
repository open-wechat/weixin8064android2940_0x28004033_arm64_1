package o14;

import android.content.Context;
import android.content.Intent;
import b45.u5;
import bu0.x2;
import bu0.z;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sport.model.t;
import com.tencent.mm.pluginsdk.model.a3;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.widget.dialog.r3;
import dl.mt;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import jc3.i;
import m14.g;
import nt0.b2;
import nt0.e2;
import nt0.n8;
import nt0.w1;
import nt0.w6;
import nt0.x7;
import oq4.l;
import org.json.JSONException;
import p53.s1;
import rt.c0;
import tw4.e1;
import vj.o;

/* loaded from: classes7.dex */
public class c implements vo4.a, u0 {

    /* renamed from: m, reason: collision with root package name */
    public static final String f315947m = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=wechat_movement_faq/index";

    /* renamed from: d, reason: collision with root package name */
    public final Context f315948d;

    /* renamed from: e, reason: collision with root package name */
    public d3 f315949e;

    /* renamed from: f, reason: collision with root package name */
    public r f315950f;

    /* renamed from: g, reason: collision with root package name */
    public CheckBoxPreference f315951g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBoxPreference f315952h;

    /* renamed from: i, reason: collision with root package name */
    public r3 f315953i;

    public c(Context context) {
        this.f315948d = context;
    }

    @Override // vo4.a
    public boolean R(r rVar, d3 d3Var, boolean z16, int i16) {
        this.f315950f = rVar;
        this.f315949e = d3Var;
        h0 h0Var = (h0) rVar;
        h0Var.g(R.xml.f50378a1);
        this.f315951g = (CheckBoxPreference) h0Var.h("contact_info_top_sport");
        this.f315952h = (CheckBoxPreference) h0Var.h("contact_info_not_disturb");
        a();
        return true;
    }

    public final void a() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((h0) this.f315950f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f315949e.h1(), this.f315949e.l2(), this.f315948d.getString(R.string.bir));
        if (!this.f315949e.u2()) {
            helperHeaderPreference.V(0);
            ((h0) this.f315950f).m("contact_info_sport_install", false);
            ((h0) this.f315950f).m("contact_info_sport_uninstall", true);
            ((h0) this.f315950f).m("contact_info_go_to_sport", true);
            ((h0) this.f315950f).m("contact_info_go_to_my_profile", true);
            ((h0) this.f315950f).m("contact_info_invite_friend", true);
            ((h0) this.f315950f).m("contact_info_common_problem", true);
            ((h0) this.f315950f).m("contact_info_record_data", true);
            ((h0) this.f315950f).m("contact_info_privacy_and_notification", true);
            ((h0) this.f315950f).m("contact_info_top_sport", true);
            ((h0) this.f315950f).m("contact_info_not_disturb", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((h0) this.f315950f).m("contact_info_sport_install", true);
        ((h0) this.f315950f).m("contact_info_sport_uninstall", false);
        ((h0) this.f315950f).m("contact_info_go_to_sport", false);
        ((h0) this.f315950f).m("contact_info_go_to_my_profile", false);
        ((h0) this.f315950f).m("contact_info_invite_friend", false);
        ((h0) this.f315950f).m("contact_info_common_problem", false);
        ((h0) this.f315950f).m("contact_info_record_data", false);
        ((h0) this.f315950f).m("contact_info_privacy_and_notification", false);
        ((h0) this.f315950f).m("contact_info_top_sport", false);
        ((h0) this.f315950f).m("contact_info_not_disturb", false);
        if (((q3) n8.b().s()).M(this.f315949e.h1())) {
            this.f315951g.W(true);
        } else {
            this.f315951g.W(false);
        }
        if (b2.N(this.f315949e)) {
            this.f315952h.W(true);
        } else {
            this.f315952h.W(false);
        }
    }

    @Override // vo4.a
    public boolean b(String str) throws JSONException, IOException {
        boolean zEquals = "contact_info_record_data".equals(str);
        Context context = this.f315948d;
        if (zEquals) {
            Intent intent = new Intent();
            intent.setClassName(context, "com.tencent.mm.plugin.exdevice.ui.ExdeviceRankDataSourceUI");
            Context context2 = this.f315948d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/sport/ui/widget/ContactWidgetSport", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/sport/ui/widget/ContactWidgetSport", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if ("contact_info_top_sport".equals(str)) {
            if (this.f315951g.V()) {
                g.a(20);
                b2.q0(this.f315949e.h1(), true, true);
            } else {
                g.a(21);
                b2.y0(this.f315949e.h1(), true, true);
            }
        } else if ("contact_info_not_disturb".equals(str)) {
            if (this.f315952h.V()) {
                g.a(22);
                b2.m0(this.f315949e, true);
            } else {
                g.a(23);
                b2.v0(this.f315949e, true);
            }
        } else if ("contact_info_go_to_sport".equals(str)) {
            Intent intent2 = new Intent();
            intent2.putExtra("Chat_User", this.f315949e.h1());
            intent2.putExtra("finish_direct", true);
            l.u(context, ".ui.chatting.ChattingUI", intent2, null);
            g.a(19);
        } else if ("contact_info_go_to_my_profile".equals(str)) {
            String strS = w1.s();
            if (x8.K0(strS)) {
                m2.e("MicroMsg.Sport.ContactWidgetSport", "Get username from UserInfo return null or nil.", null);
                return false;
            }
            Intent intent3 = new Intent();
            intent3.putExtra(d4.COL_USERNAME, strS);
            l.j(context, "exdevice", ".ui.ExdeviceProfileUI", intent3, null);
            g.a(3);
        } else if ("contact_info_invite_friend".equals(str)) {
            Intent intent4 = new Intent();
            intent4.putExtra("Select_Talker_Name", this.f315949e.h1());
            intent4.putExtra("Select_block_List", this.f315949e.h1());
            intent4.putExtra("Select_Conv_Type", 3);
            intent4.putExtra("Select_Send_Card", true);
            intent4.putExtra("mutil_select_is_ret", true);
            l.v(context, ".ui.transmit.SelectConversationUI", intent4, 1);
            g.a(4);
        } else if ("contact_info_common_problem".equals(str)) {
            Intent intent5 = new Intent();
            intent5.putExtra("KPublisherId", "custom_menu");
            intent5.putExtra("pre_username", this.f315949e.h1());
            intent5.putExtra("prePublishId", "custom_menu");
            intent5.putExtra("preUsername", this.f315949e.h1());
            intent5.putExtra("preChatName", this.f315949e.h1());
            intent5.putExtra("preChatTYPE", e2.a(this.f315949e.h1(), this.f315949e.h1()));
            intent5.putExtra("rawUrl", f315947m);
            intent5.putExtra("geta8key_username", this.f315949e.h1());
            intent5.putExtra("from_scence", 1);
            l.j(context, "webview", ".ui.tools.WebViewUI", intent5, null);
            g.a(5);
        } else if ("contact_info_privacy_and_notification".equals(str)) {
            l.h(context, "exdevice", ".ui.ExdeviceSettingUI");
        } else if ("contact_info_sport_install".equals(str)) {
            g.a(13);
            r3 r3VarP = e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.iwq), true, true, null);
            this.f315953i = r3VarP;
            r3VarP.show();
            n8.e().a(30, this);
            LinkedList linkedList = new LinkedList();
            linkedList.add("gh_43f2581f6fd6");
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(1);
            n8.e().g(new a3(1, linkedList, linkedList2, "", ""));
            t.b(true);
        } else if ("contact_info_sport_uninstall".equals(str)) {
            g.a(14);
            e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new b(this), null);
        } else if ("contact_info_clear_data".equals(str)) {
            Context context3 = this.f315948d;
            e1.z(context3, context3.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new a(this), null);
        }
        return false;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1 && i16 == 1 && intent != null) {
            ArrayList arrayListP1 = x8.P1(intent.getStringExtra("received_card_name").split(","));
            String stringExtra = intent.getStringExtra("custom_send_text");
            Iterator it = arrayListP1.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ((u5) s1.a()).ga("gh_43f2581f6fd6", str, d3.E4(str), null);
                if (!x8.K0(stringExtra)) {
                    SendMsgEvent sendMsgEvent = new SendMsgEvent();
                    mt mtVar = sendMsgEvent.f52094g;
                    mtVar.f213611a = str;
                    mtVar.f213612b = stringExtra;
                    mtVar.f213613c = b2.A(str);
                    mtVar.f213614d = 0;
                    sendMsgEvent.e();
                }
            }
        }
    }

    @Override // vo4.a
    public boolean onDetach() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        o oVarB;
        if (n1Var instanceof a3) {
            n8.e().s(30, this);
            if (i16 == 0 && i17 == 0) {
                String strL = ((a3) n1Var).L();
                m2.j("MicroMsg.Sport.ContactWidgetSport", "bind fitness contact %s success", strL);
                d3 d3VarN = ((o3) n8.b().r()).n("gh_43f2581f6fd6", true);
                if (d3VarN == null || x8.K0(strL)) {
                    m2.e("MicroMsg.Sport.ContactWidgetSport", "respUsername == " + strL + ", contact = " + d3VarN, null);
                } else {
                    if (d3.u4(d3VarN.h1())) {
                        String strH1 = d3VarN.h1();
                        if (strH1 == null) {
                            strH1 = "";
                        }
                        oVarB = z.b(strH1);
                        if (oVarB != null) {
                            oVarB.field_username = strL;
                        }
                        x2.Ka().e(strH1);
                        d3VarN.P1(strH1);
                    } else {
                        oVarB = null;
                    }
                    d3VarN.c2(strL);
                    if (((int) d3VarN.f61774x2) == 0) {
                        ((o3) n8.b().r()).i0(d3VarN);
                    }
                    if (((int) d3VarN.f61774x2) <= 0) {
                        m2.e("MicroMsg.Sport.ContactWidgetSport", "addContact : insert contact failed", null);
                    } else {
                        b2.k0(d3VarN);
                        d3 d3VarN2 = ((o3) n8.b().r()).n(d3VarN.h1(), true);
                        if (oVarB != null) {
                            x2.Ka().insert(oVarB);
                        } else {
                            o oVarB2 = z.b(d3VarN2.h1());
                            if (oVarB2 == null || oVarB2.Z0()) {
                                ((w6) x7.a()).f(d3VarN2.h1(), "");
                                ((w) ((c0) n0.c(c0.class))).Ia(d3VarN2.h1());
                            } else if (d3VarN2.J4()) {
                                ((w6) x7.a()).f(d3VarN2.h1(), "");
                                ((w) ((c0) n0.c(c0.class))).Ia(d3VarN2.h1());
                            }
                        }
                    }
                }
                x2.Ka().replace(x2.Ka().g1(d3VarN.h1()));
                n8.b().q().w(327825, Boolean.TRUE);
                i.ga().h(3, 1, 0, "", null);
                m2.j("MicroMsg.NewTips.NewTipsManager", "dancy register local newtips, tipsId:%s, tipsVersion:%s, key:%s", 3, 1, "");
            } else {
                m2.e("MicroMsg.Sport.ContactWidgetSport", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i16 == 4 && ((i17 == -2 || i17 == -101 || i17 == -24) && !x8.K0(str))) {
                    co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, str, 1).show();
                }
            }
            r3 r3Var = this.f315953i;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            a();
        }
    }
}

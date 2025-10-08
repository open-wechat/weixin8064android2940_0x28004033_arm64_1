package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class c implements vo4.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: n, reason: collision with root package name */
    public static final String f170123n = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.f48127fy2) + "/touch/product/wechatpay_app.html?scene_id=kf594";

    /* renamed from: d, reason: collision with root package name */
    public final Context f170124d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f170125e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f170126f;

    /* renamed from: g, reason: collision with root package name */
    public int f170127g;

    /* renamed from: h, reason: collision with root package name */
    public CheckBoxPreference f170128h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBoxPreference f170129i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f170130m;

    public c(Context context) {
        this.f170124d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        this.f170126f = rVar;
        this.f170125e = d3Var;
        this.f170127g = i16;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.f50382a5);
        this.f170128h = (CheckBoxPreference) h0Var.h("contact_info_wxpay_business_collection_top");
        this.f170129i = (CheckBoxPreference) h0Var.h("contact_info_wxpay_business_collection_not_disturb");
        a();
        return true;
    }

    public final void a() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f170126f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f170125e.h1(), this.f170125e.l2(), this.f170124d.getString(R.string.bjm));
        if (!this.f170125e.u2()) {
            helperHeaderPreference.V(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_install", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_uninstall", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_go_to", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_not_disturb", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_help", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_clear_data", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_install", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_uninstall", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_go_to", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_top", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_not_disturb", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_help", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170126f).m("contact_info_wxpay_business_collection_clear_data", false);
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f170125e.h1())) {
            this.f170128h.W(true);
        } else {
            this.f170128h.W(false);
        }
        if (nt0.b2.N(this.f170125e)) {
            this.f170129i.W(true);
        } else {
            this.f170129i.W(false);
        }
    }

    @Override // vo4.a
    public boolean b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayBussinessCollection", "handleEvent key:%s", str);
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_go_to", str);
        Context context = this.f170124d;
        if (zD0) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", this.f170125e.h1());
            intent.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_top", str)) {
            if (this.f170128h.V()) {
                nt0.b2.q0(this.f170125e.h1(), true, true);
                return false;
            }
            nt0.b2.y0(this.f170125e.h1(), true, true);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_not_disturb", str)) {
            if (this.f170129i.V()) {
                nt0.b2.m0(this.f170125e, true);
                return false;
            }
            nt0.b2.v0(this.f170125e, true);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_help", str)) {
            com.tencent.mm.wallet_core.ui.r1.Y(context, f170123n, true);
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_clear_data", str)) {
            Context context2 = this.f170124d;
            tw4.e1.z(context2, context2.getString(R.string.bcu), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new a(this), null);
            return false;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_install", str)) {
            if (!com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_business_collection_uninstall", str)) {
                return false;
            }
            tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.f46324sl), context.getString(R.string.f46319sg), new b(this), null);
            return false;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.f46545yv), context.getString(R.string.iwq), true, true, null);
        this.f170130m = r3VarP;
        r3VarP.show();
        rg0.j1.d().a(30, this);
        LinkedList linkedList = new LinkedList();
        linkedList.add("gh_e087bb5b95e6");
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(Integer.valueOf(this.f170127g));
        rg0.j1.d().g((com.tencent.mm.modelbase.n1) ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).aa(1, linkedList, linkedList2, "", ""));
        return false;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vj.o oVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayBussinessCollection", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (n1Var instanceof gr.l) {
            rg0.j1.d().s(30, this);
            if (i16 == 0 && i17 == 0) {
                String strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayBussinessCollection", "bind fitness contact %s success", strL);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_e087bb5b95e6", true);
                if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayBussinessCollection", "respUsername == " + strL + ", contact = " + d3VarN, null);
                } else {
                    if (com.tencent.mm.storage.d3.u4(d3VarN.h1())) {
                        String strH1 = d3VarN.h1();
                        if (strH1 == null) {
                            strH1 = "";
                        }
                        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).getClass();
                        oVarB = bu0.z.b(strH1);
                        if (oVarB != null) {
                            oVarB.field_username = strL;
                        }
                        ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).aa(strH1);
                        d3VarN.P1(strH1);
                    } else {
                        oVarB = null;
                    }
                    d3VarN.c2(strL);
                    if (((int) d3VarN.f61774x2) == 0) {
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().i0(d3VarN);
                    }
                    if (((int) d3VarN.f61774x2) <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayBussinessCollection", "addContact : insert contact failed", null);
                    } else {
                        nt0.b2.k0(d3VarN);
                        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3VarN.h1(), true);
                        if (oVarB != null) {
                            ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).fa(oVarB);
                        } else {
                            yt.v2 v2Var = (yt.v2) bv4.n0.c(yt.v2.class);
                            String strH12 = d3VarN2.h1();
                            ((xt.q) v2Var).getClass();
                            vj.o oVarB2 = bu0.z.b(strH12);
                            if (oVarB2 == null || oVarB2.Z0()) {
                                ((nt0.w6) nt0.x7.a()).f(d3VarN2.h1(), "");
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                            } else if (d3VarN2.J4()) {
                                ((nt0.w6) nt0.x7.a()).f(d3VarN2.h1(), "");
                                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ia(d3VarN2.h1());
                            }
                        }
                    }
                }
                yt.v2 v2Var2 = (yt.v2) bv4.n0.c(yt.v2.class);
                String strH13 = d3VarN.h1();
                ((xt.q) v2Var2).getClass();
                vj.o oVarB3 = bu0.z.b(strH13);
                if (oVarB3 != null) {
                    ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).ga(oVarB3);
                }
                rg0.j1.u().d().w(327825, Boolean.TRUE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayBussinessCollection", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f170130m;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            a();
        }
    }
}

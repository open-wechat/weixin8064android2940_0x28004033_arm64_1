package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ar3;
import wq4.el3;
import wq4.g86;
import wq4.jh5;
import wq4.q66;
import wq4.r66;
import wq4.z76;

/* loaded from: classes7.dex */
public class l implements vo4.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Context f170351d;

    /* renamed from: e */
    public com.tencent.mm.storage.d3 f170352e;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f170353f;

    /* renamed from: g */
    public CheckBoxPreference f170354g;

    /* renamed from: h */
    public CheckBoxPreference f170355h;

    /* renamed from: i */
    public Dialog f170356i = null;

    /* renamed from: m */
    public TextView f170357m;

    /* renamed from: n */
    public com.tencent.mm.ui.widget.dialog.r3 f170358n;

    public l(Context context) {
        this.f170351d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "onAttach", null);
        this.f170353f = rVar;
        this.f170352e = d3Var;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.a7);
        this.f170354g = (CheckBoxPreference) h0Var.h("contact_info_wxpay_hk_notify_top");
        this.f170355h = (CheckBoxPreference) h0Var.h("contact_info_wxpay_hk_notify_not_disturb");
        a();
        rg0.j1.d().a(6855, this);
        rg0.j1.d().g(new jf4.i());
        Context context = this.f170351d;
        if (!(context instanceof MMPreference)) {
            return true;
        }
        ((MMPreference) context).getBottomMask().getLayoutParams().height = context.getResources().getDimensionPixelSize(R.dimen.cn);
        ((MMPreference) context).getBottomMask().setBackgroundResource(R.drawable.cxl);
        View bottomMask = ((MMPreference) context).getBottomMask();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(bottomMask, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayHKNotify", "onAttach", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/storage/Contact;ZI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMask.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(bottomMask, "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayHKNotify", "onAttach", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/storage/Contact;ZI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    public final void a() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f170353f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f170352e.h1(), this.f170352e.l2(), this.f170351d.getString(R.string.bjy));
        if (!this.f170352e.u2()) {
            helperHeaderPreference.V(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_install", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_uninstall", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_go_to", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_not_disturb", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_help", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_clear_data", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_install", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_uninstall", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_go_to", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_top", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_not_disturb", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_help", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).m("contact_info_wxpay_hk_notify_clear_data", false);
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f170352e.h1())) {
            this.f170354g.W(true);
        } else {
            this.f170354g.W(false);
        }
        if (nt0.b2.N(this.f170352e)) {
            this.f170355h.W(true);
        } else {
            this.f170355h.W(false);
        }
    }

    @Override // vo4.a
    public boolean b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "handleEvent key:%s", str);
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_go_to", str);
        Context context = this.f170351d;
        if (zD0) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", this.f170352e.h1());
            intent.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_top", str)) {
            if (this.f170354g.V()) {
                nt0.b2.q0(this.f170352e.h1(), true, true);
            } else {
                nt0.b2.y0(this.f170352e.h1(), true, true);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_not_disturb", str)) {
            if (this.f170355h.V()) {
                nt0.b2.m0(this.f170352e, true);
            } else {
                nt0.b2.v0(this.f170352e, true);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_help", str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "click Help button ", null);
            rg0.j1.i();
            String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WX_PAY_HK_PLUGIN_HELP_URL_STRING_SYNC, null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                tw4.e1.x(context, context.getString(R.string.l0g), "", context.getString(R.string.ke6), new w(this));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "jump to h5:%s ", str2);
                com.tencent.mm.wallet_core.ui.r1.Y(context, str2, true);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_clear_data", str)) {
            tw4.e1.z(context, context.getString(R.string.bcu), "", context.getString(R.string.sl), context.getString(R.string.sg), new n(this), null);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_install", str)) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.iwq), true, true, null);
            this.f170358n = r3VarP;
            r3VarP.show();
            rg0.j1.d().a(30, this);
            LinkedList linkedList = new LinkedList();
            linkedList.add("gh_b4af18eac3d5");
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(1);
            rg0.j1.d().g((com.tencent.mm.modelbase.n1) ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).aa(1, linkedList, linkedList2, "", ""));
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_hk_notify_uninstall", str)) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
            TextView textView = new TextView(context);
            textView.setGravity(17);
            textView.setHeight(is4.a.b(context, 56));
            textView.setTextSize(12.0f);
            textView.setTextColor(context.getResources().getColor(R.color.FG_1));
            textView.setText(context.getResources().getString(R.string.bju));
            i1Var.r(textView, false);
            i1Var.Q1 = true;
            i1Var.f198461i = new r(this);
            i1Var.f198469q = new s(this);
            i1Var.u();
        }
        return false;
    }

    @Override // vo4.a
    public View c() {
        com.tencent.mm.plugin.wallet_core.utils.y0 y0Var = com.tencent.mm.plugin.wallet_core.utils.y0.f170970a;
        if (!y0Var.a()) {
            return null;
        }
        Context context = this.f170351d;
        View viewInflate = ad.b(context).inflate(R.layout.e16, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.soe);
        this.f170357m = textView;
        if (textView != null) {
            if (y0Var.b()) {
                this.f170357m.setText(context.getString(R.string.o2j));
            } else {
                this.f170357m.setText(context.getString(R.string.o2k));
            }
            sj.b(this.f170357m);
            com.tencent.mm.pluginsdk.ui.span.d1.a(this.f170357m, new di5.l() { // from class: com.tencent.mm.plugin.wallet_core.ui.l$$a
                @Override // di5.l
                public final Object invoke(Object obj) {
                    View view = (View) obj;
                    l lVar = this.f170359d;
                    lVar.getClass();
                    com.tencent.mm.plugin.wallet_core.utils.y0 y0Var2 = com.tencent.mm.plugin.wallet_core.utils.y0.f170970a;
                    if (y0Var2.b()) {
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("checkServiceCloseUseCase", ITransmitKvData.create(), new m(lVar, view));
                    } else {
                        y0Var2.c(lVar.f170351d, new l$$b(lVar, view));
                    }
                    return oh5.f0.f319900a;
                }
            });
        }
        return viewInflate;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "onActivityResult", null);
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "requestCode == REQUEST_CODE_DISABLE_PAY_HK", null);
            if (this.f170356i == null) {
                Context context = this.f170351d;
                this.f170356i = tw4.e1.N(context, null, 3, R.style.i6, context.getString(R.string.ggc), true, true, new o(this));
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            q qVar = new q(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(qVar, 1000L, false);
        }
    }

    @Override // vo4.a
    public boolean onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "onDetach", null);
        rg0.j1.d().s(30, this);
        rg0.j1.d().s(6855, this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        vj.o oVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (n1Var instanceof gr.l) {
            rg0.j1.d().s(30, this);
            if (i16 == 0 && i17 == 0) {
                String strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "bind fitness contact %s success", strL);
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_b4af18eac3d5", true);
                if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "respUsername == " + strL + ", contact = " + d3VarN, null);
                } else {
                    if (com.tencent.mm.storage.d3.u4(d3VarN.h1())) {
                        String strH1 = d3VarN.h1();
                        if (strH1 == null) {
                            strH1 = "";
                        }
                        ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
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
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "addContact : insert contact failed", null);
                    } else {
                        nt0.b2.k0(d3VarN);
                        com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3VarN.h1(), true);
                        if (oVarB != null) {
                            ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).fa(oVarB);
                        } else {
                            yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
                            String strH12 = d3VarN2.h1();
                            ((xt.o) u2Var).getClass();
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
                yt.u2 u2Var2 = (yt.u2) bv4.n0.c(yt.u2.class);
                String strH13 = d3VarN.h1();
                ((xt.o) u2Var2).getClass();
                vj.o oVarB3 = bu0.z.b(strH13);
                if (oVarB3 != null) {
                    ((xt.q) ((yt.v2) bv4.n0.c(yt.v2.class))).ga(oVarB3);
                }
                rg0.j1.u().d().w(327825, Boolean.TRUE);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
                }
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f170358n;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            a();
            return;
        }
        if (n1Var instanceof jf4.i) {
            rg0.j1.d().s(6855, this);
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "NetSceneGetPayHKPlugin fail!", null);
                return;
            }
            el3 el3Var = ((jf4.i) n1Var).f279694f;
            if (el3Var == null) {
                el3Var = new el3();
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(el3Var.f398266f)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "response.support_center_url\uff1a%s", el3Var.f398266f);
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WX_PAY_HK_PLUGIN_HELP_URL_STRING_SYNC, el3Var.f398266f);
                rg0.j1.i();
                rg0.j1.u().d().i(true);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(el3Var.f398265e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "response.disable_hk_wallet_url\uff1a%s", el3Var.f398265e);
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WX_PAY_HK_PLUGIN_DISABLE_URL_STRING_SYNC, el3Var.f398265e);
                rg0.j1.i();
                rg0.j1.u().d().i(true);
            }
            r66 r66Var = el3Var.f398264d;
            if (r66Var == null || (linkedList = r66Var.f408800e) == null || linkedList.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "NetSceneGetPayHKPlugin no data", null);
                return;
            }
            int iN = ((com.tencent.mm.ui.base.preference.h0) this.f170353f).n("contact_info_wxpay_hk_notify_go_to");
            Iterator it = el3Var.f398264d.f408800e.iterator();
            while (it.hasNext()) {
                ar3 ar3Var = (ar3) it.next();
                if (ar3Var.f395042e.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "ItemSectionViewData is null", null);
                } else {
                    iN++;
                    Context context = this.f170351d;
                    ((com.tencent.mm.ui.base.preference.h0) this.f170353f).d(new PreferenceSmallCategory(context, null), iN);
                    Iterator it5 = ar3Var.f395042e.iterator();
                    while (it5.hasNext()) {
                        q66 q66Var = (q66) it5.next();
                        if (!q66Var.f408070e.isEmpty()) {
                            LinkedList linkedList2 = q66Var.f408071f;
                            if (!linkedList2.isEmpty()) {
                                g86 g86Var = (g86) q66Var.f408070e.get(0);
                                g86 g86Var2 = (g86) linkedList2.get(0);
                                jh5 jh5Var = q66Var.f408076n;
                                if (!g86Var.f399719d.isEmpty()) {
                                    LinkedList linkedList3 = g86Var.f399719d;
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(((z76) linkedList3.get(0)).f415806f) && jh5Var != null) {
                                        iN++;
                                        u uVar = new u(this, context);
                                        uVar.S(((z76) linkedList3.get(0)).f415806f);
                                        uVar.G = R.layout.byv;
                                        if (!g86Var2.f399719d.isEmpty()) {
                                            LinkedList linkedList4 = g86Var2.f399719d;
                                            if (!com.tencent.mm.sdk.platformtools.x8.K0(((z76) linkedList4.get(0)).f415806f)) {
                                                uVar.P(((z76) linkedList4.get(0)).f415806f);
                                            }
                                        }
                                        ((com.tencent.mm.ui.base.preference.h0) this.f170353f).d(uVar, iN);
                                        uVar.f186182f = new v(this, g86Var, jh5Var);
                                    }
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "TableCellViewData inner data null", null);
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayHKNotify", "TableCellViewData data null", null);
                    }
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f170353f).notifyDataSetChanged();
        }
    }
}

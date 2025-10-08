package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WeChatPayPluginReportStruct;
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
import wq4.av4;
import wq4.g86;
import wq4.jh5;
import wq4.q66;
import wq4.r66;
import wq4.z76;

/* loaded from: classes7.dex */
public class x implements vo4.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: n */
    public static final String f170741n = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf1";

    /* renamed from: d */
    public final Context f170742d;

    /* renamed from: e */
    public com.tencent.mm.storage.d3 f170743e;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f170744f;

    /* renamed from: g */
    public CheckBoxPreference f170745g;

    /* renamed from: h */
    public CheckBoxPreference f170746h;

    /* renamed from: i */
    public TextView f170747i;

    /* renamed from: m */
    public com.tencent.mm.ui.widget.dialog.r3 f170748m;

    public x(Context context) {
        this.f170742d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        this.f170744f = rVar;
        this.f170743e = d3Var;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.a8);
        this.f170745g = (CheckBoxPreference) h0Var.h("contact_info_wxpay_notify_top");
        this.f170746h = (CheckBoxPreference) h0Var.h("contact_info_wxpay_notify_not_disturb");
        d();
        rg0.j1.d().a(1820, this);
        rg0.j1.d().g(new jf4.j());
        Context context = this.f170742d;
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
        ie0.a.d(bottomMask, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayNotify", "onAttach", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/storage/Contact;ZI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        bottomMask.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(bottomMask, "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayNotify", "onAttach", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/storage/Contact;ZI)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    public final void a(int i16) {
        WeChatPayPluginReportStruct weChatPayPluginReportStruct = new WeChatPayPluginReportStruct();
        weChatPayPluginReportStruct.f59989d = i16;
        weChatPayPluginReportStruct.k();
    }

    @Override // vo4.a
    public boolean b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "handleEvent key:%s", str);
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_go_to", str);
        Context context = this.f170742d;
        if (zD0) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", this.f170743e.h1());
            intent.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_top", str)) {
            if (this.f170745g.V()) {
                nt0.b2.q0(this.f170743e.h1(), true, true);
                a(3);
            } else {
                nt0.b2.y0(this.f170743e.h1(), true, true);
                a(4);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_not_disturb", str)) {
            if (this.f170746h.V()) {
                nt0.b2.m0(this.f170743e, true);
                a(5);
            } else {
                nt0.b2.v0(this.f170743e, true);
                a(6);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_help", str)) {
            com.tencent.mm.wallet_core.ui.r1.Y(context, f170741n, true);
            a(7);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_customer_support", str)) {
            com.tencent.mm.wallet_core.ui.r1.d0("gh_21958f90f0d7@app", "/user-service/pages/im/index.html?sceneCode=WxpayPluginSetting", 0, com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX);
            a(7);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_clear_data", str)) {
            Context context2 = this.f170742d;
            tw4.e1.z(context2, context2.getString(R.string.bcu), "", context.getString(R.string.sl), context.getString(R.string.sg), new z(this), null);
            a(8);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_install", str)) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.iwq), true, true, null);
            this.f170748m = r3VarP;
            r3VarP.show();
            rg0.j1.d().a(30, this);
            LinkedList linkedList = new LinkedList();
            linkedList.add("gh_3dfda90e39d6");
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(1);
            rg0.j1.d().g((com.tencent.mm.modelbase.n1) ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).aa(1, linkedList, linkedList2, "", ""));
            a(10);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_notify_uninstall", str)) {
            tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.sl), context.getString(R.string.sg), new a0(this), null);
            a(9);
        }
        return false;
    }

    @Override // vo4.a
    public View c() {
        com.tencent.mm.plugin.wallet_core.utils.y0 y0Var = com.tencent.mm.plugin.wallet_core.utils.y0.f170970a;
        if (!y0Var.a()) {
            return null;
        }
        Context context = this.f170742d;
        View viewInflate = ad.b(context).inflate(R.layout.e16, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.soe);
        this.f170747i = textView;
        if (textView != null) {
            if (y0Var.b()) {
                this.f170747i.setText(context.getString(R.string.o2j));
            } else {
                this.f170747i.setText(context.getString(R.string.o2k));
            }
            sj.b(this.f170747i);
            com.tencent.mm.pluginsdk.ui.span.d1.a(this.f170747i, new di5.l() { // from class: com.tencent.mm.plugin.wallet_core.ui.x$$a
                @Override // di5.l
                public final Object invoke(Object obj) {
                    x xVar = this.f170749d;
                    xVar.getClass();
                    com.tencent.mm.plugin.wallet_core.utils.y0 y0Var2 = com.tencent.mm.plugin.wallet_core.utils.y0.f170970a;
                    if (y0Var2.b()) {
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("checkServiceCloseUseCase", ITransmitKvData.create(), new y(xVar));
                    } else {
                        y0Var2.c(xVar.f170742d, new x$$b(xVar));
                    }
                    return oh5.f0.f319900a;
                }
            });
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "[getBottomView] payBottomTips:" + this.f170747i.hashCode() + ", root:" + viewInflate.hashCode() + ",this:" + hashCode(), null);
        }
        return viewInflate;
    }

    public final void d() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f170744f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f170743e.h1(), this.f170743e.l2(), this.f170742d.getString(R.string.bk3));
        if (!this.f170743e.u2()) {
            helperHeaderPreference.V(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_install", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_uninstall", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_go_to", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_not_disturb", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_help", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_customer_support", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_clear_data", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_install", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_uninstall", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_go_to", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_top", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_not_disturb", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_help", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_customer_support", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).m("contact_info_wxpay_notify_clear_data", false);
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f170743e.h1())) {
            this.f170745g.W(true);
        } else {
            this.f170745g.W(false);
        }
        if (nt0.b2.N(this.f170743e)) {
            this.f170746h.W(true);
        } else {
            this.f170746h.W(false);
        }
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
        LinkedList linkedList;
        vj.o oVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (!(n1Var instanceof gr.l)) {
            if (n1Var instanceof jf4.j) {
                rg0.j1.d().s(1820, this);
                if (i16 != 0 || i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "NetSceneGetPayPlugin fail!", null);
                    return;
                }
                av4 av4Var = ((jf4.j) n1Var).f279698f;
                if (av4Var == null) {
                    av4Var = new av4();
                }
                r66 r66Var = av4Var.f395124d;
                if (r66Var == null || (linkedList = r66Var.f408800e) == null || linkedList.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "NetSceneGetPayPlugin no data", null);
                    return;
                }
                int iN = ((com.tencent.mm.ui.base.preference.h0) this.f170744f).n("contact_info_wxpay_notify_clear_data");
                Iterator it = av4Var.f395124d.f408800e.iterator();
                while (it.hasNext()) {
                    ar3 ar3Var = (ar3) it.next();
                    if (ar3Var.f395042e.isEmpty()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "ItemSectionViewData is null", null);
                    } else {
                        iN++;
                        Context context = this.f170742d;
                        ((com.tencent.mm.ui.base.preference.h0) this.f170744f).d(new PreferenceSmallCategory(context, null), iN);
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
                                            c0 c0Var = new c0(this, context, g86Var);
                                            c0Var.S(((z76) linkedList3.get(0)).f415806f);
                                            c0Var.G = R.layout.byv;
                                            if (!g86Var2.f399719d.isEmpty()) {
                                                LinkedList linkedList4 = g86Var2.f399719d;
                                                if (!com.tencent.mm.sdk.platformtools.x8.K0(((z76) linkedList4.get(0)).f415806f)) {
                                                    c0Var.P(((z76) linkedList4.get(0)).f415806f);
                                                }
                                            }
                                            ((com.tencent.mm.ui.base.preference.h0) this.f170744f).d(c0Var, iN);
                                            c0Var.f186182f = new d0(this, g86Var, jh5Var);
                                        }
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "TableCellViewData inner data null", null);
                                }
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "TableCellViewData data null", null);
                        }
                    }
                }
                ((com.tencent.mm.ui.base.preference.h0) this.f170744f).notifyDataSetChanged();
                return;
            }
            return;
        }
        rg0.j1.d().s(30, this);
        if (i16 == 0 && i17 == 0) {
            String strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayNotify", "bind fitness contact %s success", strL);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_3dfda90e39d6", true);
            if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayNotify", "respUsername == " + strL + ", contact = " + d3VarN, null);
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
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayNotify", "addContact : insert contact failed", null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayNotify", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
            }
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f170748m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        d();
    }
}

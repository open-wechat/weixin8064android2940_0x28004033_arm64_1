package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WeChatPayCollectionPluginReportStruct;
import com.tencent.mm.pluginsdk.ui.preference.HelperHeaderPreference;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ar3;
import wq4.g86;
import wq4.jh5;
import wq4.q66;
import wq4.r66;
import wq4.yc3;
import wq4.z76;

/* loaded from: classes7.dex */
public class k implements vo4.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Context f170331d;

    /* renamed from: e */
    public com.tencent.mm.storage.d3 f170332e;

    /* renamed from: f */
    public com.tencent.mm.ui.base.preference.r f170333f;

    /* renamed from: g */
    public CheckBoxPreference f170334g;

    /* renamed from: h */
    public CheckBoxPreference f170335h;

    /* renamed from: i */
    public com.tencent.mm.ui.widget.dialog.r3 f170336i;

    /* renamed from: m */
    public final List f170337m = new ArrayList();

    public k(Context context) {
        this.f170331d = context;
    }

    @Override // vo4.a
    public boolean R(com.tencent.mm.ui.base.preference.r rVar, com.tencent.mm.storage.d3 d3Var, boolean z16, int i16) {
        this.f170333f = rVar;
        this.f170332e = d3Var;
        com.tencent.mm.ui.base.preference.h0 h0Var = (com.tencent.mm.ui.base.preference.h0) rVar;
        h0Var.g(R.xml.a6);
        this.f170334g = (CheckBoxPreference) h0Var.h("contact_info_wxpay_collection_top");
        this.f170335h = (CheckBoxPreference) h0Var.h("contact_info_wxpay_collection_not_disturb");
        g();
        yc3 yc3Var = new yc3();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WX_PAY_REVEIVE_PLUGIN_CONFIG_STRING_SYNC, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "etReceiptAssisPluginResponse failed", null);
        } else {
            try {
                yc3Var.parseFrom(str.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxPay.ContactWidgetWxPayCollection", "parseConfig exp, " + e16.getLocalizedMessage(), null);
            }
        }
        f(yc3Var);
        rg0.j1.d().a(2860, this);
        rg0.j1.d().g(new jf4.l());
        return true;
    }

    public final void a(int i16) {
        WeChatPayCollectionPluginReportStruct weChatPayCollectionPluginReportStruct = new WeChatPayCollectionPluginReportStruct();
        weChatPayCollectionPluginReportStruct.f59988d = i16;
        weChatPayCollectionPluginReportStruct.k();
    }

    @Override // vo4.a
    public boolean b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "handleEvent key:%s", str);
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_go_to", str);
        Context context = this.f170331d;
        if (zD0) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", this.f170332e.h1());
            intent.putExtra("finish_direct", true);
            oq4.l.u(context, ".ui.chatting.ChattingUI", intent, null);
            a(3);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_top", str)) {
            if (this.f170334g.V()) {
                nt0.b2.q0(this.f170332e.h1(), true, true);
                a(4);
            } else {
                nt0.b2.y0(this.f170332e.h1(), true, true);
                a(5);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_not_disturb", str)) {
            if (this.f170335h.V()) {
                nt0.b2.m0(this.f170332e, true);
                a(6);
            } else {
                nt0.b2.v0(this.f170332e, true);
                a(7);
            }
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_help", str)) {
            com.tencent.mm.wallet_core.ui.r1.d0("gh_106decc2eec5@app", "/pages/product/productInfo/product.html?code=A4075&producttitle=\u6536\u6b3e\u5c0f\u8d26\u672c&scene_id=kf5662", 0, com.tencent.mm.plugin.appbrand.jsapi.webview.c0.CTRL_INDEX);
            a(8);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_clear_data", str)) {
            Context context2 = this.f170331d;
            tw4.e1.z(context2, context2.getString(R.string.bcu), "", context.getString(R.string.sl), context.getString(R.string.sg), new e(this), null);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_install", str)) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.iwq), true, true, null);
            this.f170336i = r3VarP;
            r3VarP.show();
            rg0.j1.d().a(30, this);
            LinkedList linkedList = new LinkedList();
            linkedList.add("gh_f0a92aa7146c");
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(1);
            rg0.j1.d().g((com.tencent.mm.modelbase.n1) ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).aa(1, linkedList, linkedList2, "", ""));
            com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
            yt.q2 q2Var = (yt.q2) bv4.n0.c(yt.q2.class);
            j jVar = new j(this);
            ((xt.i) q2Var).getClass();
            s1Var.g(new bu0.r2(jVar));
            a(11);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0("contact_info_wxpay_collection_uninstall", str)) {
            tw4.e1.z(context, context.getString(R.string.iws), "", context.getString(R.string.sl), context.getString(R.string.sg), new f(this), null);
        }
        return false;
    }

    public final void d() {
        List list = this.f170337m;
        if (list == null || ((ArrayList) list).size() <= 0) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).v((Preference) it.next());
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).notifyDataSetChanged();
        ((ArrayList) list).clear();
    }

    public final void e(yc3 yc3Var) {
        String str;
        r66 r66Var;
        LinkedList linkedList;
        if (yc3Var == null || (r66Var = yc3Var.f415103d) == null || (linkedList = r66Var.f408800e) == null || linkedList.isEmpty()) {
            str = " ";
        } else {
            try {
                str = new String(yc3Var.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "save config exp, " + e16.getLocalizedMessage(), null);
            }
        }
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WX_PAY_REVEIVE_PLUGIN_CONFIG_STRING_SYNC, str);
        rg0.j1.i();
        rg0.j1.u().d().i(true);
    }

    public final void f(yc3 yc3Var) {
        r66 r66Var;
        LinkedList linkedList;
        if (!this.f170332e.u2()) {
            d();
            return;
        }
        d();
        if (yc3Var == null || (r66Var = yc3Var.f415103d) == null || (linkedList = r66Var.f408800e) == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "NetSceneGetPayPlugin no data", null);
            return;
        }
        int iN = ((com.tencent.mm.ui.base.preference.h0) this.f170333f).n("contact_info_wxpay_collection_go_to");
        Iterator it = yc3Var.f415103d.f408800e.iterator();
        while (it.hasNext()) {
            ar3 ar3Var = (ar3) it.next();
            if (ar3Var.f395042e.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "ItemSectionViewData is null", null);
            } else {
                iN++;
                Context context = this.f170331d;
                PreferenceSmallCategory preferenceSmallCategory = new PreferenceSmallCategory(context, null);
                ((com.tencent.mm.ui.base.preference.h0) this.f170333f).d(preferenceSmallCategory, iN);
                List list = this.f170337m;
                ((ArrayList) list).add(preferenceSmallCategory);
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
                                    h hVar = new h(this, context);
                                    hVar.S(((z76) linkedList3.get(0)).f415806f);
                                    hVar.G = R.layout.byv;
                                    if (!g86Var2.f399719d.isEmpty()) {
                                        LinkedList linkedList4 = g86Var2.f399719d;
                                        if (!com.tencent.mm.sdk.platformtools.x8.K0(((z76) linkedList4.get(0)).f415806f)) {
                                            hVar.P(((z76) linkedList4.get(0)).f415806f);
                                        }
                                    }
                                    ((com.tencent.mm.ui.base.preference.h0) this.f170333f).d(hVar, iN);
                                    ((ArrayList) list).add(hVar);
                                    hVar.f186182f = new i(this, g86Var, jh5Var);
                                }
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "TableCellViewData inner data null", null);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "TableCellViewData data null", null);
                }
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).notifyDataSetChanged();
    }

    public final void g() {
        HelperHeaderPreference helperHeaderPreference = (HelperHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f170333f).h("contact_info_header_helper");
        helperHeaderPreference.T(this.f170332e.h1(), this.f170332e.l2(), this.f170331d.getString(R.string.bjr));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "contact.getUsername():%s", this.f170332e.h1());
        if (!this.f170332e.u2()) {
            helperHeaderPreference.V(0);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_install", false);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_uninstall", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_go_to", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_top", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_not_disturb", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_help", true);
            ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_clear_data", true);
            return;
        }
        helperHeaderPreference.V(1);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_install", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_uninstall", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_go_to", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_top", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_not_disturb", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_help", false);
        ((com.tencent.mm.ui.base.preference.h0) this.f170333f).m("contact_info_wxpay_collection_clear_data", false);
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(this.f170332e.h1())) {
            this.f170334g.W(true);
        } else {
            this.f170334g.W(false);
        }
        if (nt0.b2.N(this.f170332e)) {
            this.f170335h.W(true);
        } else {
            this.f170335h.W(false);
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
        vj.o oVarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (!(n1Var instanceof gr.l)) {
            if (n1Var instanceof jf4.l) {
                rg0.j1.d().s(2860, this);
                if (i16 != 0 || i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "NetSceneGetPayPlugin fail!", null);
                    return;
                }
                yc3 yc3Var = ((jf4.l) n1Var).f279715f;
                if (yc3Var == null) {
                    yc3Var = new yc3();
                }
                f(yc3Var);
                e(yc3Var);
                return;
            }
            return;
        }
        rg0.j1.d().s(30, this);
        if (i16 == 0 && i17 == 0) {
            String strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxPay.ContactWidgetWxPayCollection", "bind fitness contact %s success", strL);
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_f0a92aa7146c", true);
            if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "respUsername == " + strL + ", contact = " + d3VarN, null);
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
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "addContact : insert contact failed", null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxPay.ContactWidgetWxPayCollection", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            if (i16 == 4 && i17 == -24 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
            }
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f170336i;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        g();
    }
}

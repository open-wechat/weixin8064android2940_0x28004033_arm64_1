package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import java.util.HashMap;
import wq4.eg4;

/* loaded from: classes6.dex */
public class h8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f174761d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f174762e;

    public h8(n7 n7Var, WebViewUI webViewUI, Bundle bundle) {
        this.f174761d = webViewUI;
        this.f174762e = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle;
        WebViewUI webViewUI = this.f174761d;
        if (webViewUI == null || webViewUI.isFinishing() || (bundle = this.f174762e) == null) {
            return;
        }
        String string = bundle.getString("key_bag_icon");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            HandOffURL handOffURL = webViewUI.f173775m2;
            if (handOffURL != null) {
                handOffURL.setIcon(string == null ? "" : string);
            }
            mk4.d dVar = webViewUI.f173801v2;
            if (dVar != null) {
                dVar.K(string);
            }
            webViewUI.f173783p2.a2(string);
        }
        String string2 = bundle.getString("key_brand_name");
        String string3 = bundle.getString("key_brand_user_name");
        String string4 = bundle.getString("key_title");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string3)) {
            webViewUI.getIntent().putExtra("srcUsername", string3);
        }
        webViewUI.getIntent().putExtra("show_forward_mp", bundle.getBoolean("show_forward_mp"));
        com.tencent.mm.sdk.platformtools.m2.j("FloatBall", "currentMpInfo, brandName:%s, title:%s", string2, string4);
        ed edVar = webViewUI.f173777n2;
        if (edVar != null) {
            String string5 = bundle.getString("key_url");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string5)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewUIStyleHelper", "updateCurrentInfo url is null", null);
            } else {
                String strF = edVar.f(string5);
                HashMap map = (HashMap) ed.f174065s;
                Bundle bundle2 = (Bundle) map.get(strF);
                if (bundle2 == null) {
                    map.put(strF, bundle);
                } else {
                    bundle.putBoolean("key_current_info_show", bundle2.getBoolean("key_current_info_show"));
                    map.put(strF, bundle);
                }
                if (bundle.getBoolean("key_show_live_top_bar", true) && edVar.k() && ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(string5)) {
                    if (edVar.i(bundle)) {
                        edVar.q();
                    }
                    edVar.r(bundle.getString("key_brand_user_name"));
                } else {
                    edVar.n();
                }
            }
        }
        webViewUI.R6();
        z4 z4Var = webViewUI.f173761g2;
        if (z4Var != null) {
            ((HashMap) z4.f177508u).put(z4Var.m(z4Var.f177521i), Boolean.valueOf(bundle.getBoolean("key_forbidForward")));
            boolean z16 = bundle.getBoolean("key_enable_share_image_watermark", false);
            if (z16) {
                if (z4Var.f177521i.isEmpty()) {
                    z4Var.f177521i = z4Var.j();
                }
                ((HashMap) z4.f177509v).put(z4Var.m(z4Var.f177521i), new bu0.h0(z4Var.m(z4Var.f177521i), z16, bundle.getString("key_brand_name", ""), bundle.getString("key_alias", ""), bundle.getInt("key_brand_service_type", 0), bundle.getInt("key_image_watermark_type", 0), bundle.getString("key_share_image_watermark_params", "")));
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string4) && webViewUI.getMMTitle() != null) {
            string4 = webViewUI.getMMTitle().toString();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
            BallInfo ballInfo = webViewUI.f173783p2.f87720d;
            if (com.tencent.mm.sdk.platformtools.x8.K0(ballInfo != null ? ballInfo.f87651x : null)) {
                webViewUI.f173783p2.b2(string2);
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(webViewUI.f173801v2.C.getString(4))) {
                webViewUI.f173801v2.L(string2);
            }
            HandOffURL handOffURL2 = webViewUI.f173775m2;
            if (handOffURL2 != null && com.tencent.mm.sdk.platformtools.x8.K0(handOffURL2.getTitle()) && !com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                webViewUI.f173775m2.setTitle(string2);
            }
        } else {
            mk4.d dVar2 = webViewUI.f173801v2;
            if (dVar2 != null) {
                dVar2.L(string4);
            }
            webViewUI.f173783p2.b2(string4);
            HandOffURL handOffURL3 = webViewUI.f173775m2;
            if (handOffURL3 != null) {
                handOffURL3.setTitle(string4);
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            mk4.d dVar3 = webViewUI.f173801v2;
            if (dVar3 != null) {
                MultiTaskInfo multiTaskInfo = dVar3.f13397a;
                eg4 eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
                if (eg4VarE0 != null) {
                    eg4VarE0.set(0, string2);
                }
                dVar3.I();
            }
            HandOffURL handOffURL4 = webViewUI.f173775m2;
            if (handOffURL4 != null) {
                handOffURL4.setDisplaySourceName(string2);
            }
        }
        if (webViewUI.f173775m2 != null) {
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(webViewUI.f173775m2);
        }
        String string6 = bundle.getString("key_menu_recent_read_url", "");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string6)) {
            webViewUI.f173764h2.f173860z = string6;
        }
        String string7 = bundle.getString("key_menu_underline_url", "");
        if (com.tencent.mm.sdk.platformtools.x8.K0(string7)) {
            return;
        }
        webViewUI.f173764h2.A = string7;
    }
}

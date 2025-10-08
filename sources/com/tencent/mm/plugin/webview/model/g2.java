package com.tencent.mm.plugin.webview.model;

import android.app.Dialog;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.vc;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.rl4;
import wq4.sl4;

/* loaded from: classes6.dex */
public abstract class g2 {

    /* renamed from: a */
    public static long f172853a;

    /* renamed from: b */
    public static long f172854b;

    public static void a(com.tencent.mm.plugin.webview.stub.v0 v0Var, String str, int i16, ArrayList arrayList, q1 q1Var, boolean z16, int i17, h2 h2Var, Context context) {
        if (v0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OauthAuthorizeLogic", "doOauthAuthorizeConfirm invoker null", null);
            return;
        }
        f172854b = System.currentTimeMillis();
        rl4 rl4Var = new rl4();
        rl4Var.f409156d = str;
        rl4Var.f409157e = i16;
        rl4Var.f409158f = new LinkedList(arrayList);
        com.tencent.mm.plugin.webview.core.n2 n2Var = (com.tencent.mm.plugin.webview.core.n2) h2Var;
        rl4Var.f409160h = n2Var.c();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = rl4Var;
        lVar.f66575b = new sl4();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_authorize_confirm";
        lVar.f66577d = vc.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new r1(v0Var, q1Var, z16, context, n2Var));
    }

    public static void b(boolean z16, String str, Bundle bundle, Context context, h2 h2Var, q1 q1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeConfirmSceneEnd suc: %b", Boolean.valueOf(z16));
        if (context == null || ((WebViewUI) context).isFinishing()) {
            return;
        }
        com.tencent.mm.plugin.webview.core.m2 m2Var = (com.tencent.mm.plugin.webview.core.m2) q1Var;
        com.tencent.mm.plugin.webview.core.c3 c3Var = (com.tencent.mm.plugin.webview.core.c3) m2Var.f171860a.get();
        if (c3Var != null) {
            com.tencent.mm.plugin.webview.core.c3.e1(c3Var, vc.CTRL_INDEX);
        }
        HashMap map = (HashMap) m2Var.f171861b;
        if (map.containsKey(Integer.valueOf(vc.CTRL_INDEX))) {
            kotlin.jvm.internal.o.d(map.get(Integer.valueOf(vc.CTRL_INDEX)));
            map.put(Integer.valueOf(vc.CTRL_INDEX), Integer.valueOf(((Number) r0).intValue() - 1));
        } else {
            map.put(Integer.valueOf(vc.CTRL_INDEX), 0);
        }
        if (!z16) {
            ((rd5.t0) rd5.t0.f344539d).B(new e2(context, str, h2Var));
        } else {
            if (bundle == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeConfirmSceneEnd resp null", null);
                return;
            }
            String string = bundle.getString("redirect_url");
            if (x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeConfirmSceneEnd redirect null", null);
            } else {
                ((com.tencent.mm.plugin.webview.core.n2) h2Var).b(string, 9);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeConfirmSceneEnd redirectUrl: %s", string);
            }
        }
    }

    public static void c(boolean z16, String str, Bundle bundle, Context context, com.tencent.mm.plugin.webview.stub.v0 v0Var, h2 h2Var, q1 q1Var, int i16, int i17, Dialog dialog) {
        Context baseContext = context;
        if (baseContext instanceof MutableContextWrapper) {
            baseContext = ((MutableContextWrapper) baseContext).getBaseContext();
        }
        Context context2 = baseContext;
        boolean z17 = bundle.getBoolean("is_tourist_oauth");
        String string = bundle.getString("tourist_banner_wording");
        String string2 = bundle.getString("redirect_url");
        String strD = d(bundle.getString("oauth_url"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeSceneEnd suc: %b, isTouristOauth:%b, appID:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), strD);
        vk4.b bVar = vk4.b.INSTANCE;
        if (!z16) {
            com.tencent.mm.plugin.webview.core.n2 n2Var = (com.tencent.mm.plugin.webview.core.n2) h2Var;
            n2Var.a();
            ((rd5.t0) rd5.t0.f344539d).B(new v1(context2, str, n2Var));
            bVar.a(strD == null ? "" : strD, f172853a, 2, 1, 0, 0, i17);
            bVar.b(1, (int) (System.currentTimeMillis() - f172853a), i17);
            return;
        }
        boolean z18 = bundle.getBoolean("is_recent_has_auth");
        boolean z19 = bundle.getBoolean("is_silence_auth");
        if (z18 || z19) {
            com.tencent.mm.plugin.webview.core.n2 n2Var2 = (com.tencent.mm.plugin.webview.core.n2) h2Var;
            n2Var2.a();
            if (x8.K0(string2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeSceneEnd redirect null", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "onOauthAuthorizeSceneEnd isRecentHasAuth:%b isSilenceAuth:%b redirectUrl:%s", Boolean.valueOf(z18), Boolean.valueOf(z19), string2);
                ((l20.e) ((m20.e) bv4.n0.c(m20.e.class))).aa(context2, com.tencent.mm.model.gdpr.a.OPENSDK, strD, new x1(n2Var2, strD, i17, string2));
                return;
            }
        }
        com.tencent.mm.plugin.webview.core.n2 n2Var3 = (com.tencent.mm.plugin.webview.core.n2) h2Var;
        if (n2Var3.e() && z17 && !x8.K0(string2)) {
            ((rd5.t0) rd5.t0.f344539d).B(new y1(n2Var3, string2, string));
            return;
        }
        n2Var3.a();
        boolean z26 = bundle.getBoolean("is_use_new_page", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "isUseNewPage = %b", Boolean.valueOf(z26));
        if (z26) {
            ((rd5.t0) rd5.t0.f344539d).B(new z1(n2Var3, context2, bundle, i16, dialog));
        } else {
            c2 c2Var = new c2(context2, strD, n2Var3, i17, bundle, v0Var, q1Var, i16);
            if ((context2 instanceof WebViewUI) && ((WebViewUI) context2).isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "showWebAuthorizeDialog isFinishing", null);
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new f2(context2, i2.a((ArrayList) bundle.getSerializable("scope_list")), bundle.getString("appname"), bundle.getString("appicon_url"), c2Var));
            }
        }
        bVar.b(1, (int) (System.currentTimeMillis() - f172853a), i17);
    }

    public static String d(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("appid");
            if (!x8.K0(queryParameter)) {
                return queryParameter;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "parseAppId try case not sensitive, oauthUrl:%s", str);
            return Uri.parse(str.toLowerCase()).getQueryParameter("appid");
        } catch (Exception unused) {
            return null;
        }
    }
}

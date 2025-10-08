package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class ma extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ma f176238d = new ma();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Context context = env.f247396a;
        if (!(context instanceof WebViewUI)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetBizCustomSharePanel", "setBizCustomSharePanel fail, webview ui is null", null);
            env.f247399d.c(msg.f247558c, msg.f247564i + ":fail, webview ui is null", null);
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        WebViewUI webViewUI = (WebViewUI) context;
        if (webViewUI.f173764h2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetBizCustomSharePanel", "setBizCustomSharePanel fail, menuHelper is null", null);
            env.f247399d.c(msg.f247558c, msg.f247564i + ":fail, menuHelper is null", null);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetBizCustomSharePanel", "setBizCustomSharePanel", null);
        com.tencent.mm.plugin.webview.ui.tools.a6 a6Var = webViewUI.f173764h2;
        Map map = msg.f247333a;
        com.tencent.mm.plugin.webview.ui.tools.w3 w3Var = a6Var.f173855u;
        synchronized (w3Var) {
            com.tencent.mm.sdk.platformtools.m2.j(w3Var.f176820d, "updatePanelInfo", null);
            ((ArrayList) w3Var.f176824h).clear();
            ((LinkedHashMap) com.tencent.mm.plugin.webview.ui.tools.w3.L).clear();
            if (map == null) {
                w3Var.f176825i = false;
                w3Var.f176826j = null;
            } else {
                Object obj = map.get("actions");
                String str = obj instanceof String ? (String) obj : null;
                w3Var.K = str;
                w3Var.f176826j = w3Var.k(str);
                if (w3Var.i()) {
                    com.tencent.mm.sdk.platformtools.m2.j(w3Var.f176820d, "update panel info while showing, try to show again", null);
                    w3Var.m(w3Var.f176821e, w3Var.f176818b, w3Var.f176819c);
                }
            }
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 345;
    }

    @Override // gj4.q2
    public String c() {
        return "setBizCustomSharePanel";
    }
}

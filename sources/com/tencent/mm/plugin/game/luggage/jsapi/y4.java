package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y4 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "setNavigationBarStatus";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.setNavigationBarStatus", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a;
        if (x0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.setNavigationBarStatus", "no page", null);
            bVar.c("no_page", null);
        } else {
            boolean zOptBoolean = jSONObject.optBoolean("navigationBarHidden", false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.setNavigationBarStatus", "gamelog.jsapi, WebView, invokeInOwn,set navigationBarHidden %b", Boolean.valueOf(zOptBoolean));
            com.tencent.mm.plugin.appbrand.utils.s4.b(new x4(this, zOptBoolean, x0Var));
            bVar.a();
        }
    }
}

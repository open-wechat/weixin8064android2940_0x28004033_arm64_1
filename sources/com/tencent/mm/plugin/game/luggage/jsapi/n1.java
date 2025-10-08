package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.ui.lk;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n1 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "insertWebView";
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
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("viewId");
        int iA = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, jSONObject.optInt("left"));
        int iA2 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, jSONObject.optInt("top"));
        int iA3 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, jSONObject.optInt("width"));
        int iA4 = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, jSONObject.optInt("height"));
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a;
        x0Var.getClass();
        x0Var.F(new com.tencent.mm.plugin.game.luggage.page.g0(x0Var, strOptString, strOptString2, iA3, iA4, iA, iA2));
        bVar.a();
    }
}

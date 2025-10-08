package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class w extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "downloadGameResource";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (com.tencent.mm.plugin.webview.luggage.util.a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownloadGameResource", "downloadGameResource isTeenMode and ignore", null);
            com.tencent.mm.plugin.webview.luggage.util.a.b(context);
            q5Var.a("cancel", null);
        } else {
            try {
                String strOptString = new JSONObject(str).optString("appId", "");
                ((com.tencent.mm.plugin.game.h0) vt2.a1.a()).getClass();
                zu2.g.f447568a.h(strOptString, 0, -1L);
                q5Var.a(null, null);
            } catch (JSONException unused) {
                q5Var.a("fail", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

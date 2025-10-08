package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "addGameDownloadTask";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        if (com.tencent.mm.plugin.webview.luggage.util.a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddGameDownloadTask", "addGameDownloadTask isTeenMode and ignore", null);
            com.tencent.mm.plugin.webview.luggage.util.a.b(context);
            q5Var.a("cancel", null);
            return;
        }
        try {
            com.tencent.mm.plugin.downloader_app.model.a aVarB = com.tencent.mm.plugin.downloader_app.model.a.b(new JSONObject(str));
            hx.a2 a2Var = (hx.a2) bv4.n0.c(hx.a2.class);
            b bVar = new b(this, q5Var);
            ((gx.c2) a2Var).getClass();
            com.tencent.mm.plugin.downloader.model.j1.c(context, aVarB, false, bVar);
        } catch (JSONException unused) {
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

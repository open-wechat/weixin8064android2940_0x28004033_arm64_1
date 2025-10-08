package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;

/* loaded from: classes.dex */
public class z extends s5 {
    @Override // zc.c
    public String b() {
        return "checkJsApi";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCheckJsApi", "invoke", null);
        bVar.c("fail", null);
    }
}

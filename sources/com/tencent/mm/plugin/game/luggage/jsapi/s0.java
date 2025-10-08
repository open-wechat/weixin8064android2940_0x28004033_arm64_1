package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;

/* loaded from: classes.dex */
public class s0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getLocalWePkgInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLocalWePkgInfo", "invokeInMM", null);
        com.tencent.mm.sdk.platformtools.x3.h(new r0(this, q5Var));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

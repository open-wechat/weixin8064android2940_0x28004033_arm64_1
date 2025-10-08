package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;

/* loaded from: classes.dex */
public class e4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setFontSizeCallback";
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
        int iOptInt = bVar.f443392b.f380908c.optInt("fontSize");
        ((rd5.t0) rd5.t0.f344539d).B(new d4(this, bVar, iOptInt));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetFrontSizeCallback", "doSetFontSizeCb, fontSize = " + iOptInt, null);
        bVar.a();
    }
}

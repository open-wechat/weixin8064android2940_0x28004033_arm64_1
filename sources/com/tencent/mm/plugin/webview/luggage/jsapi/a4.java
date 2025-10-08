package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class a4 extends s5 {
    @Override // zc.c
    public String b() {
        return "setBounceBackground";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetBounceBackground", "invokeInOwn", null);
        String strOptString = bVar.f443392b.f380908c.optString("backgroundColor");
        if (x8.K0(strOptString)) {
            bVar.c("invalid_data", null);
            return;
        }
        com.tencent.mm.plugin.webview.luggage.e0 e0Var = (com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a;
        e0Var.M.post(new com.tencent.mm.plugin.webview.luggage.v0(e0Var, strOptString));
        bVar.a();
    }
}

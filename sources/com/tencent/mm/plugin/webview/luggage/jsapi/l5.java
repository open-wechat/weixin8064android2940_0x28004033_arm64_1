package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;

/* loaded from: classes6.dex */
public class l5 extends s5 {
    @Override // zc.c
    public String b() {
        return "showOptionMenu";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowOptionMenu", "invoke", null);
        com.tencent.mm.plugin.webview.luggage.y1 y1Var = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172155t;
        if (y1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowOptionMenu", "actionBar is null", null);
            return;
        }
        for (com.tencent.mm.plugin.webview.luggage.menu.z zVar : y1Var.getMenuHelp().f172537a) {
            if (!zVar.f172542d) {
                zVar.f172541c = false;
            }
        }
        bVar.a();
    }
}

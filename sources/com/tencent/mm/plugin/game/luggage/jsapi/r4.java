package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class r4 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "setDownloadWidgetEntrance";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetDownloadWidgetEntrance", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSetDownloadWidgetEntrance", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("show", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetDownloadWidgetEntrance", "download widget show:%b", Boolean.valueOf(zOptBoolean));
        com.tencent.mm.plugin.webview.luggage.y1 y1Var = ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f172155t;
        if (y1Var instanceof com.tencent.mm.plugin.game.luggage.page.u) {
            com.tencent.mm.plugin.game.luggage.page.u uVar = (com.tencent.mm.plugin.game.luggage.page.u) y1Var;
            uVar.getClass();
            ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.plugin.game.luggage.page.q(uVar, zOptBoolean));
        }
        bVar.a();
    }
}

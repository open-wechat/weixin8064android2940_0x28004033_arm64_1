package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class q1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "jumpDownloaderWidget";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiJumpDownloaderWidget", e16, "", new Object[0]);
            jSONObject = null;
        }
        String strOptString = jSONObject != null ? jSONObject.optString("appId") : "";
        Intent intent = new Intent();
        intent.putExtra("appId", strOptString);
        intent.putExtra("view_task", true);
        intent.putExtra("from_scene", 4);
        intent.addFlags(268435456);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(context, intent, new p1(this, q5Var));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

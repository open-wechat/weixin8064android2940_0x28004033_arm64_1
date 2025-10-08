package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r3 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "recordOperateUserData";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            kotlin.jvm.internal.o.d(q5Var);
            q5Var.a("fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRecordOperateUserData", "data: " + jSONObjectE, null);
        String strOptString = jSONObjectE.optString("datalist");
        if (strOptString != null) {
            je.e.b(new lf0.e(strOptString), q3.f131322d);
        }
        kotlin.jvm.internal.o.d(q5Var);
        q5Var.a(null, null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

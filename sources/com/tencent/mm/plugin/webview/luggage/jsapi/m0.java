package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class m0 extends s5 {
    @Override // zc.c
    public String b() {
        return "disableBounceScroll";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDisableBounceScroll", "invoke", null);
        JSONArray jSONArrayOptJSONArray = bVar.f443392b.f380908c.optJSONArray("place");
        if (jSONArrayOptJSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDisableBounceScroll", "placeArray is null", null);
            bVar.c("fail", null);
            return;
        }
        boolean z16 = false;
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            if ("top".equalsIgnoreCase(jSONArrayOptJSONArray.optString(i16))) {
                z16 = true;
            }
        }
        if (!z16) {
            bVar.a();
            return;
        }
        com.tencent.mm.plugin.webview.luggage.e0 e0Var = (com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a;
        e0Var.M.post(new com.tencent.mm.plugin.webview.luggage.w0(e0Var));
        bVar.a();
    }
}

package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l0 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getGameData";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetGameData", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetGameData", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        zc.a aVar = (zc.a) bVar.f443391a;
        String str = "wx62d9035fd4fd2059";
        if (aVar instanceof com.tencent.mm.plugin.game.luggage.page.x0) {
            com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) aVar;
            String strB = x0Var.K.b();
            if (x8.K0(strB)) {
                String strS = x0Var.s();
                if (strS == null) {
                    strS = "";
                }
                Uri uri = Uri.parse(strS);
                if (uri.getHost() == null || !uri.getHost().equals(w9.a(R.string.fxy))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetGameData", "appId is null", null);
                    bVar.c("appid_null", null);
                    return;
                }
            } else {
                str = strB;
            }
        }
        String strOptString = jSONObject.optString("key");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetGameData", "key is null", null);
            bVar.c("null_key", null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("appId", str);
            bundle.putString("key", strOptString);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, k0.class, new j0(this, bVar));
        }
    }
}

package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class x1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.NAME;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenBusinessView", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            bVar.c("request data is null", null);
            return;
        }
        String strOptString = jSONObject.optString("businessType", "");
        String strOptString2 = jSONObject.optString("referrerAppId", "");
        String strU = ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).u();
        HashMap map = new HashMap();
        if (x8.K0(strOptString)) {
            map.put("err_code", -4);
            bVar.b("openBusinessView:fail invalid businessType", map);
            return;
        }
        if (x8.K0(strOptString2)) {
            map.put("err_code", -1);
            bVar.b("openBusinessView:fail invalid referrerAppId", map);
            return;
        }
        String strOptString3 = jSONObject.optString("envVersion", "");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        int i16 = !strOptString3.equals("trial") ? !strOptString3.equals("develop") ? 0 : 1 : 2;
        String strOptString4 = jSONObject.optString("queryString", "");
        Bundle bundle = new Bundle();
        bundle.putString("businessType", strOptString);
        bundle.putString("queryString", strOptString4);
        bundle.putString("referrerAppId", strOptString2);
        bundle.putString("referrerUrl", strU);
        bundle.putInt("versionType", i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenBusinessView", "doOpenBusinessView appid:%s, businessType:%s, queryString:%s, referrerUrl:%s", strOptString2, strOptString, strOptString4, strU);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiOpenBusinessView$OpenWxAppData(bundle), w1.class, new u1(this, map, bVar));
    }
}

package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x20;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "batchUpdateWepkg";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiBatchUpdateWepkg", "invokeInMM", null);
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiBatchUpdateWepkg", "data is null", null);
            q5Var.a("fail", null);
            return;
        }
        String strOptString = jSONObject.optString("pkgIdList");
        if (!x8.K0(strOptString)) {
            try {
                JSONArray jSONArray = new JSONArray(strOptString);
                if (jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        arrayList.add(jSONArray.optString(i16));
                    }
                    if (!x8.L0(arrayList)) {
                        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
                        x20 x20Var = wepkgNotifyEvent.f52338g;
                        x20Var.f214538a = 8;
                        x20Var.f214544g = 0;
                        x20Var.f214545h = arrayList;
                        wepkgNotifyEvent.e();
                        q5Var.a(null, null);
                        return;
                    }
                }
            } catch (JSONException unused2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiBatchUpdateWepkg", "data is not json", null);
            }
        }
        q5Var.a("fail", null);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

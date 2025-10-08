package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "addWebViewReportExtInfo";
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
        if (bVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("addWebViewReportExtInfo", "invoke", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("addWebViewReportExtInfo", "data is null", null);
            bVar.c("null_data", null);
            return;
        }
        String strOptString = jSONObject.optString("webviewReportExtInfoDict");
        if (strOptString == null || strOptString.length() == 0) {
            bVar.c("webviewReportExtInfoDict is null", null);
            return;
        }
        zc.a aVar = (zc.a) bVar.f443391a;
        if (!(aVar instanceof com.tencent.mm.plugin.webview.luggage.e0)) {
            bVar.c("page is not LuggageMMWebPage", null);
            return;
        }
        String strU = ((com.tencent.mm.plugin.webview.luggage.e0) aVar).u();
        kotlin.jvm.internal.o.f(strU, "getUrl(...)");
        kotlin.jvm.internal.o.d(strOptString);
        nv2.e eVar = nv2.e.f314821a;
        nv2.e.f314824d.put(strU, strOptString);
        bVar.a();
    }
}

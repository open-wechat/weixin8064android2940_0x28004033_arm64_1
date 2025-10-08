package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class s5 extends r5 {
    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5, zc.c
    public void a(zc.b bVar) throws JSONException {
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject.optLong("liteCallbackId", 0L) != 0) {
            super.a(bVar);
            return;
        }
        String strU = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u();
        zc.d dVar = bVar.f443391a;
        zc.o0 o0Var = ((com.tencent.mm.plugin.webview.luggage.e0) dVar).f443451i;
        int i16 = o0Var != null ? o0Var.f443435r : 0;
        com.tencent.mm.plugin.webview.permission.d dVar2 = ((com.tencent.mm.plugin.webview.luggage.e0) dVar).f172144J;
        String strP = dVar2 != null ? dVar2.p(strU) : null;
        if (x8.K0(strP)) {
            strP = strU;
        }
        GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).s());
        if (gameWebPerformanceInfoB != null) {
            gameWebPerformanceInfoB.f64184o = 1;
        }
        try {
            jSONObject.put("currentUrl", strU);
            jSONObject.put("shareUrl", strP);
            jSONObject.put("webviewId", i16);
            zc.d dVar3 = bVar.f443391a;
            if (((com.tencent.mm.plugin.webview.luggage.e0) dVar3).K != null) {
                jSONObject.put("preVerifyAppId", ((com.tencent.mm.plugin.webview.luggage.e0) dVar3).K.b());
            }
            if (getClass().getName().equals(w3.class.getName())) {
                jSONObject.put("sendAppMessageScene", w3.f172462f);
                jSONObject.put("sourceUserName", w3.f172461e);
                w3.f172462f = 0;
            }
        } catch (JSONException unused) {
        }
        super.a(bVar);
    }
}

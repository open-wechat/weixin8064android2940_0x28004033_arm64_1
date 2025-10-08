package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.preload.IAppBrandBatchPreloadController;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v extends s5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.i4.NAME;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Predownload.WebViewJsApiBatchPreloadMiniProgram", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            return;
        }
        String strPreload = ((IAppBrandBatchPreloadController) bv4.n0.c(IAppBrandBatchPreloadController.class)).preload(jSONObject, true);
        if (x8.K0(strPreload)) {
            bVar.c("error", null);
        } else if ("ok".equalsIgnoreCase(strPreload)) {
            bVar.a();
        } else {
            bVar.c(strPreload, null);
        }
    }
}

package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y extends r5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCancelDownloadTask", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("fail", null);
            return;
        }
        long jOptLong = jSONObjectE.optLong("download_id");
        if (jOptLong <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCancelDownloadTask", "fail, invalid downloadId = " + jOptLong, null);
            q5Var.a("invalid_downloadid", null);
            return;
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        if (com.tencent.mm.plugin.downloader.model.r0.i().t(jOptLong) > 0) {
            q5Var.a(null, null);
        } else {
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}

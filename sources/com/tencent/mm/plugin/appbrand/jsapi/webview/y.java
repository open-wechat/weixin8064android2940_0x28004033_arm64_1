package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class y implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78967a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f78968b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f78969c;

    public y(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, b0 b0Var) {
        this.f78967a = c0Var;
        this.f78968b = i16;
        this.f78969c = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webview.k
    public final void onDone() throws JSONException {
        m2.j("Luggage.JsApiTranslateHTMLWebView", "translateHTMLWebView startTrans done", null);
        b0 b0Var = this.f78969c;
        b0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f78967a.a(this.f78968b, b0Var.u(str, jSONObject));
    }
}

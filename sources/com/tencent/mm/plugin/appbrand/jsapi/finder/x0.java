package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ t8 f76441a;

    /* renamed from: b */
    public final /* synthetic */ int f76442b;

    /* renamed from: c */
    public final /* synthetic */ y0 f76443c;

    public x0(t8 t8Var, int i16, y0 y0Var) {
        this.f76441a = t8Var;
        this.f76442b = i16;
        this.f76443c = y0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        JsApiShareFinderShop$ShareFinderShopResult jsApiShareFinderShop$ShareFinderShopResult = (JsApiShareFinderShop$ShareFinderShopResult) appBrandProxyUIProcessTask$ProcessResult;
        y0 y0Var = this.f76443c;
        int i16 = this.f76442b;
        t8 t8Var = this.f76441a;
        if (jsApiShareFinderShop$ShareFinderShopResult == null) {
            m2.j("MicroMsg.Finder.JsApiShareFinderShop", "onReceiveResult, result is null", null);
            y0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, y0Var.u(str2, jSONObject));
            return;
        }
        m2.j("MicroMsg.Finder.JsApiShareFinderShop", "onReceiveResult result: " + jsApiShareFinderShop$ShareFinderShopResult.f76396d, null);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(oa.b.METHOD, jsApiShareFinderShop$ShareFinderShopResult.f76396d);
        } catch (Exception unused) {
        }
        y0Var.getClass();
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        t8Var.a(i16, y0Var.u(str2, jSONObject2));
    }
}

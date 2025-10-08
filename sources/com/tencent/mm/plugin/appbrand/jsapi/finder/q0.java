package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ox.v1;

/* loaded from: classes.dex */
public class q0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1173;
    public static final String NAME = "shareFinderProduct";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, final int i16) {
        final t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.s("MicroMsg.Finder.JsApiShareFinderProduct", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("MicroMsg.Finder.JsApiShareFinderProduct", "invoke, data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        JsApiShareFinderProduct$ShareFinderProductRequest jsApiShareFinderProduct$ShareFinderProductRequest = new JsApiShareFinderProduct$ShareFinderProductRequest();
        jsApiShareFinderProduct$ShareFinderProductRequest.f76392d = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.ipc.u uVar = new com.tencent.mm.plugin.appbrand.ipc.u() { // from class: com.tencent.mm.plugin.appbrand.jsapi.finder.q0$$a
            @Override // com.tencent.mm.plugin.appbrand.ipc.u
            public final void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
                String str;
                String str2;
                JsApiShareFinderProduct$ShareFinderProductResult jsApiShareFinderProduct$ShareFinderProductResult = (JsApiShareFinderProduct$ShareFinderProductResult) appBrandProxyUIProcessTask$ProcessResult;
                q0 q0Var = this.f76430a;
                q0Var.getClass();
                t8 t8Var2 = t8Var;
                int i17 = i16;
                if (jsApiShareFinderProduct$ShareFinderProductResult == null) {
                    m2.j("MicroMsg.Finder.JsApiShareFinderProduct", "onReceiveResult, result is null", null);
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", 0);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    t8Var2.a(i17, q0Var.u(str2, jSONObject2));
                    return;
                }
                m2.j("MicroMsg.Finder.JsApiShareFinderProduct", "onReceiveResult result: " + jsApiShareFinderProduct$ShareFinderProductResult.f76393d, null);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(oa.b.METHOD, jsApiShareFinderProduct$ShareFinderProductResult.f76393d);
                    String str4 = jsApiShareFinderProduct$ShareFinderProductResult.f76393d;
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (str4.equals("tapGiveGiftEntrance")) {
                        jSONObject3.put("ticket", ((ux.y0) ((v1) bv4.n0.c(v1.class))).fa());
                    }
                } catch (Exception unused) {
                }
                str = TextUtils.isEmpty(null) ? "ok" : null;
                str2 = str != null ? str : "";
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    jSONObject3.put("errno", 0);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                t8Var2.a(i17, q0Var.u(str2, jSONObject3));
            }
        };
        Context f139119d = t8Var.getF139119d();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiShareFinderProduct$ShareFinderProductRequest, uVar, null);
    }
}

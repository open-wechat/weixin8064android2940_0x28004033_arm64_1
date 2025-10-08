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

/* loaded from: classes.dex */
public class h0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1366;
    public static final String NAME = "shareCurrentFinderLive";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, final int i16) {
        final t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.s("JsApiShareCurrentLive", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("JsApiShareCurrentLive", "invoke, data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        JsApiShareCurrentLive$ShareCurrentLiveRequest jsApiShareCurrentLive$ShareCurrentLiveRequest = new JsApiShareCurrentLive$ShareCurrentLiveRequest();
        jsApiShareCurrentLive$ShareCurrentLiveRequest.f76384d = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.ipc.u uVar = new com.tencent.mm.plugin.appbrand.ipc.u() { // from class: com.tencent.mm.plugin.appbrand.jsapi.finder.h0$$a
            @Override // com.tencent.mm.plugin.appbrand.ipc.u
            public final void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
                String str;
                String str2;
                JsApiShareCurrentLive$ShareCurrentLiveResult jsApiShareCurrentLive$ShareCurrentLiveResult = (JsApiShareCurrentLive$ShareCurrentLiveResult) appBrandProxyUIProcessTask$ProcessResult;
                h0 h0Var = this.f76420a;
                h0Var.getClass();
                t8 t8Var2 = t8Var;
                int i17 = i16;
                if (jsApiShareCurrentLive$ShareCurrentLiveResult == null) {
                    m2.j("JsApiShareCurrentLive", "onReceiveResult, result is null", null);
                    str = TextUtils.isEmpty(null) ? "ok" : null;
                    str2 = str != null ? str : "";
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("errno", 0);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    t8Var2.a(i17, h0Var.u(str2, jSONObject2));
                    return;
                }
                m2.j("JsApiShareCurrentLive", "onReceiveResult result: " + jsApiShareCurrentLive$ShareCurrentLiveResult.f76385d, null);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(oa.b.METHOD, jsApiShareCurrentLive$ShareCurrentLiveResult.f76385d);
                } catch (Exception unused) {
                }
                str = TextUtils.isEmpty(null) ? "ok" : null;
                str2 = str != null ? str : "";
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                try {
                    jSONObject3.put("errno", 0);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                t8Var2.a(i17, h0Var.u(str2, jSONObject3));
            }
        };
        Context f139119d = t8Var.getF139119d();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiShareCurrentLive$ShareCurrentLiveRequest, uVar, null);
    }
}

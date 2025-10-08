package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class qb extends f {
    private static final int CTRL_INDEX = 118;
    private static final String NAME = "refreshSession";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        JsApiRefreshSession$RefreshSessionTask jsApiRefreshSession$RefreshSessionTask = new JsApiRefreshSession$RefreshSessionTask();
        h21.o0 o0Var = (h21.o0) lVar.b(h21.o0.class);
        if (o0Var != null) {
            jsApiRefreshSession$RefreshSessionTask.f74182p = o0Var.f258277r.f71036d;
        }
        String appId = lVar.getAppId();
        jsApiRefreshSession$RefreshSessionTask.f74175f = this;
        jsApiRefreshSession$RefreshSessionTask.f74176g = lVar;
        jsApiRefreshSession$RefreshSessionTask.f74177h = i16;
        jsApiRefreshSession$RefreshSessionTask.f74178i = appId;
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(appId);
        if (appBrandStatObjectD != null) {
            jsApiRefreshSession$RefreshSessionTask.f74183q = appBrandStatObjectD.f82713f;
        }
        jsApiRefreshSession$RefreshSessionTask.d();
    }
}

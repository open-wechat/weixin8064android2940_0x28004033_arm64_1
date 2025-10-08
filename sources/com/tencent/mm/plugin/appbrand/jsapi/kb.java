package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class kb extends f {
    private static final int CTRL_INDEX = 1070;
    private static final String NAME = "publishWechatStateActivity";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String strA;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiPublishWechatStateActivity", "invoke, env is null", null);
            return;
        }
        String appId = c0Var.getAppId();
        String str = "";
        if (appId == null) {
            appId = "";
        }
        if (jSONObject != null && (strA = ue.e.a(jSONObject, "activityToken")) != null) {
            str = strA;
        }
        PublishTextStatusParams publishTextStatusParams = new PublishTextStatusParams(appId, str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPublishWechatStateActivity", "prepareParams, publishTextStatusParams: " + publishTextStatusParams, null);
        Context f139119d = c0Var.getF139119d();
        if (f139119d == null) {
            f139119d = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(f139119d);
        jb jbVar = new jb(c0Var, i16, this);
        DoPublishTextStatusRequest doPublishTextStatusRequest = new DoPublishTextStatusRequest(publishTextStatusParams);
        ib ibVar = new ib(jbVar);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, doPublishTextStatusRequest, ibVar, null);
    }
}

package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class o1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1320;
    public static final String NAME = "requestMerchantTransfer";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestMerchantTransfer", "JsApiRequestMerchantTransfer data:" + jSONObject, null);
        jSONObject.put("sourceType", "WAAPP");
        jSONObject.put("sourceAppId", c0Var.getAppId());
        RequestMerchantTransferRequest requestMerchantTransferRequest = new RequestMerchantTransferRequest();
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        requestMerchantTransferRequest.d(string);
        String appId = c0Var.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        requestMerchantTransferRequest.c(appId);
        n1 n1Var = new n1(c0Var, i16, this);
        Context context = c0Var.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, requestMerchantTransferRequest, n1Var, null);
    }
}

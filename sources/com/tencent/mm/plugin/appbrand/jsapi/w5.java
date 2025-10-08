package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w5 extends f {
    public static final int CTRL_INDEX = 101;
    public static final String NAME = "getAppConfig";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (jSONObject == null) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetAppConfig", "data is null", null);
            return;
        }
        String appId = c0Var.getAppId();
        int iOptInt = jSONObject.optInt("type", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetAppConfig", "getAppConfig app_id:%s,type:%d", appId, Integer.valueOf(iOptInt));
        if (iOptInt <= 0) {
            c0Var.a(i16, o("fail"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetAppConfig", "type %d is invalid", Integer.valueOf(iOptInt));
            return;
        }
        JsApiGetAppConfigTask jsApiGetAppConfigTask = new JsApiGetAppConfigTask();
        jsApiGetAppConfigTask.f74104f = appId;
        jsApiGetAppConfigTask.f74107i = iOptInt;
        jsApiGetAppConfigTask.f74108m = c0Var.I0().D1();
        jsApiGetAppConfigTask.f74109n = new v5(this, iOptInt, jsApiGetAppConfigTask, c0Var, i16);
        jsApiGetAppConfigTask.d();
    }
}

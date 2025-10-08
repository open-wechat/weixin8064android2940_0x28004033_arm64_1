package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 439;
    public static final String NAME = "getInstallState";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        new JsApiGetInstallState$GetInstallStateTask(this, lVar, i16, jSONObject).d();
    }
}

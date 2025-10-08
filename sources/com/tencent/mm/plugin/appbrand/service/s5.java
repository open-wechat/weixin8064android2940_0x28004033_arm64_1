package com.tencent.mm.plugin.appbrand.service;

import com.tencent.mm.plugin.appbrand.jsapi.kf;
import com.tencent.mm.plugin.appbrand.jsapi.lf;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s5 extends com.tencent.luggage.sdk.jsapi.component.service.x1 {
    @Override // com.tencent.luggage.sdk.jsapi.component.service.x1, com.tencent.mm.plugin.appbrand.jsapi.jf
    public void a(JSONObject config) throws JSONException {
        kotlin.jvm.internal.o.g(config, "config");
        super.a(config);
        kf kfVar = lf.f76703a;
        JSONObject jSONObject = new JSONObject();
        kfVar.a(jSONObject, "env", "WeChat");
        kfVar.a(config, "host", jSONObject);
    }
}

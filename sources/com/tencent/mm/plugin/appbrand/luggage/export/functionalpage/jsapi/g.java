package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import gl.d4;
import j11.w0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g implements b {
    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b
    public String b() {
        return "sdk_openAppProfile";
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b
    public void c(WechatNativeExtraDataInvokeFunctionalPage invokeArgs, w0 appOpenBundle) {
        kotlin.jvm.internal.o.g(invokeArgs, "invokeArgs");
        kotlin.jvm.internal.o.g(appOpenBundle, "appOpenBundle");
        try {
            String strOptString = new JSONObject(invokeArgs.f80662f).optString(d4.COL_USERNAME, null);
            if (strOptString == null) {
                b.a(this, invokeArgs, null, null, 6, null);
            } else {
                d.a(null, new f(strOptString, appOpenBundle, this, invokeArgs));
            }
        } catch (JSONException unused) {
            b.a(this, invokeArgs, null, null, 6, null);
        }
    }
}

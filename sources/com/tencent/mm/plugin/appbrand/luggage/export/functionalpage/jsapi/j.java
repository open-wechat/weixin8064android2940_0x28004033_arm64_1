package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.WechatNativeExtraDataInvokeFunctionalPage;
import h21.f5;
import j11.w0;
import nc0.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j implements b {
    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b
    public String b() {
        return "sdk_openFeedback";
    }

    @Override // com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi.b
    public void c(WechatNativeExtraDataInvokeFunctionalPage invokeArgs, w0 appOpenBundle) {
        kotlin.jvm.internal.o.g(invokeArgs, "invokeArgs");
        kotlin.jvm.internal.o.g(appOpenBundle, "appOpenBundle");
        try {
            JSONObject jSONObject = new JSONObject(invokeArgs.f80662f);
            ((d0) ((oc0.u) n0.c(oc0.u.class))).da();
            String strOptString = jSONObject.optString("appId", null);
            if (strOptString == null) {
                b.a(this, invokeArgs, null, null, 6, null);
                return;
            }
            String strOptString2 = jSONObject.optString("pageId");
            int iOptInt = jSONObject.optInt("appVersion", 0);
            int iOptInt2 = jSONObject.optInt("versionType", 0);
            f5 f5Var = new f5();
            f5Var.f258179a = strOptString;
            f5Var.f258189k = strOptString2;
            f5Var.f258185g = iOptInt;
            f5Var.f258186h = iOptInt2;
            f5Var.f258188j = 16;
            d.a(null, new i(this, invokeArgs, f5Var.a()));
        } catch (JSONException unused) {
            b.a(this, invokeArgs, null, null, 6, null);
        }
    }
}

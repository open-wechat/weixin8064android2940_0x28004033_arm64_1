package com.tencent.mm.plugin.appbrand.jsapi;

import com.eclipsesource.mmv8.Platform;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class w1 {
    public static final void a(com.tencent.mm.plugin.appbrand.y component, Object jsRuntime, String str) {
        String string;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(jsRuntime, "jsRuntime");
        StringBuilder sb6 = new StringBuilder("reportCoverage(appId:");
        sb6.append(component.getAppId());
        sb6.append(", ");
        if (jsRuntime instanceof fk.q0) {
            string = "Worker";
        } else if (jsRuntime instanceof com.tencent.mm.plugin.appbrand.jsruntime.r) {
            StringBuilder sb7 = new StringBuilder("Context(");
            com.tencent.mm.plugin.appbrand.jsruntime.r rVar = (com.tencent.mm.plugin.appbrand.jsruntime.r) jsRuntime;
            sb7.append(rVar.l() ? "Main" : String.valueOf(rVar.o()));
            sb7.append(')');
            string = sb7.toString();
        } else {
            if (!(jsRuntime instanceof com.tencent.mm.plugin.appbrand.page.xc)) {
                throw new IllegalStateException("Invalid jsRuntime".toString());
            }
            StringBuilder sb8 = new StringBuilder("Page(");
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = ((com.tencent.mm.plugin.appbrand.page.xc) jsRuntime).f82161e;
            sb8.append(p5Var != null ? p5Var.e1() : null);
            sb8.append(')');
            string = sb8.toString();
        }
        sb6.append(string);
        sb6.append(", data:");
        sb6.append(str);
        sb6.append(')');
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.JSCoverageUtils", sb6.toString(), null);
        if ((str == null || str.length() == 0) || kotlin.jvm.internal.o.b("null", str) || kotlin.jvm.internal.o.b("undefined", str)) {
            return;
        }
        ICommLibReader iCommLibReaderZ = component.z();
        kotlin.jvm.internal.o.d(iCommLibReaderZ);
        JSONObject jSONObject = new JSONObject();
        AppBrandInitConfig appBrandInitConfigA0 = component.getRuntime().a0();
        kotlin.jvm.internal.o.e(appBrandInitConfigA0, "null cannot be cast to non-null type com.tencent.luggage.sdk.config.AppBrandInitConfigLU");
        jSONObject.put("userUin", rj.v.a(((AppBrandInitConfigLU) appBrandInitConfigA0).f28811x0));
        jSONObject.put("platform", Platform.ANDROID);
        jSONObject.put("CoverageData", str);
        jSONObject.put("weapplibVersion", iCommLibReaderZ.Z0());
        jSONObject.put("weapplibTime", iCommLibReaderZ.S6());
        String appId = component.getAppId();
        if (appId == null) {
            appId = "";
        }
        jSONObject.put("appId", appId);
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        ((rd5.t0) rd5.t0.f344539d).p(new v1(component, string2));
    }
}

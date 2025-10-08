package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.mm.plugin.appbrand.jsapi.if, reason: invalid class name */
/* loaded from: classes6.dex */
public final class Cif extends u5 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.StringBuilder] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public String A(com.tencent.mm.plugin.appbrand.y env, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) throws JSONException {
        String str;
        JSONObject jSONObject2;
        AppBrandSysConfigLU appBrandSysConfigLU;
        ?? r102;
        kotlin.jvm.internal.o.g(env, "env");
        if (!ym5.l.c("opConfig", jSONObject != null ? jSONObject.optString("experimentType") : null)) {
            String strZ = super.z(env, jSONObject);
            kotlin.jvm.internal.o.f(strZ, "invoke(...)");
            return strZ;
        }
        AppBrandRuntime runtime = env.getRuntime();
        if (runtime == null || (appBrandSysConfigLU = (AppBrandSysConfigLU) runtime.T(AppBrandSysConfigLU.class, false)) == null || (r102 = appBrandSysConfigLU.A.f28835f) == 0) {
            AppBrandRuntime runtime2 = env.getRuntime();
            AppBrandInitConfig appBrandInitConfigA0 = runtime2 != null ? runtime2.a0() : null;
            AppBrandInitConfigLU appBrandInitConfigLU = appBrandInitConfigA0 instanceof AppBrandInitConfigLU ? (AppBrandInitConfigLU) appBrandInitConfigA0 : null;
            if (appBrandInitConfigLU == null || (str = appBrandInitConfigLU.J1) == null) {
                com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = env instanceof com.tencent.mm.plugin.appbrand.service.c0 ? (com.tencent.mm.plugin.appbrand.service.c0) env : null;
                str = c0Var2 != null ? c0Var2.U : null;
            }
            if (str == null || str.length() == 0) {
                jSONObject2 = new JSONObject();
            } else {
                try {
                    ?? jSONObject3 = new JSONObject(str);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WAJsApiGetABTestConfig", "getOpConfig(" + env.getAppId() + "), initConfig return " + str, null);
                    str = jSONObject3;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WAJsApiGetABTestConfig", "getOpConfig(" + env.getAppId() + "), parse " + str + " from initConfig get exception:" + e16, null);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("expt_info", str);
                jSONObject2 = jSONObject4;
            }
        } else {
            try {
                JSONObject jSONObject5 = new JSONObject((String) r102);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WAJsApiGetABTestConfig", "getOpConfig(" + env.getAppId() + "), sysConfig return " + jSONObject5, null);
                jSONObject2 = jSONObject5;
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WAJsApiGetABTestConfig", "getOpConfig(" + env.getAppId() + "), parse " + r102 + " from sysConfig get exception:" + e17, null);
                jSONObject2 = r102;
            }
        }
        HashMap mapH = ph5.c1.h(new oh5.l("opConfig", jSONObject2));
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        mapH.put("errno", 0);
        String strT = t("ok", mapH);
        kotlin.jvm.internal.o.d(strT);
        return strT;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.u5, com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.y service = (com.tencent.mm.plugin.appbrand.y) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        return A(service, jSONObject, service.getF139120e());
    }
}

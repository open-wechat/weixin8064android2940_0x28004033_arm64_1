package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1491;
    public static final String NAME = "reportCrossPlatformPay";

    public static final void C(r0 r0Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, String str) {
        r0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", str + " stopListen", null);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiReportCrossPlatformPayParameter("stopListen", str), m2.class, q0.f77787d);
        Map mapK = ph5.c1.k(new oh5.l("cmdId", "clientDidStopReportSessionId"));
        k0 k0Var = new k0();
        k0Var.t(mapK);
        c0Var.w(k0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean z16;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        try {
            z16 = true;
            if (!jSONObject.has("type")) {
                z16 = false;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = z16 ? jSONObject.getString("type") : null;
        if (string == null) {
            string = "1";
        }
        String string2 = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", "JsApiReportCrossPlatformPay data:" + jSONObject + " uuid:" + string2, null);
        AppBrandRuntime runtime = c0Var.getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        p0 p0Var = new p0(string2, this, c0Var);
        String str = runtime.f70470m;
        kotlin.jvm.internal.o.f(str, "getAppId(...)");
        je.k kVar = new je.k(str);
        p0Var.invoke(kVar);
        runtime.M.a(kVar);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiReportCrossPlatformPayParameter(string, string2), m2.class, new l0(c0Var, i16, this));
    }
}

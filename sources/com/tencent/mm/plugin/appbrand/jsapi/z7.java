package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z7 extends z0 {
    public static final int CTRL_INDEX = 651;
    public static final String NAME = "markScene";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        String appId;
        QualitySessionRuntime qualitySessionRuntimeB;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null || !c0Var.isRunning()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiMarkScene", "Service dead, miss", null);
            String strO = o("fail:service dead");
            kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
            return strO;
        }
        QualitySessionRuntime qualitySessionRuntimeB2 = com.tencent.mm.plugin.appbrand.report.quality.c.b(c0Var.getAppId(), true);
        if (qualitySessionRuntimeB2 == null) {
            String strO2 = o("fail:session dead");
            kotlin.jvm.internal.o.f(strO2, "makeReturnJson(...)");
            return strO2;
        }
        int iOptInt = jSONObject != null ? jSONObject.optInt("sceneId", -1) : -1;
        if (iOptInt < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiMarkScene", "parameter fail " + iOptInt, null);
            String strO3 = o("fail:illegal argument");
            kotlin.jvm.internal.o.f(strO3, "makeReturnJson(...)");
            return strO3;
        }
        qualitySessionRuntimeB2.B.set(iOptInt);
        if (DebuggerShell.f73159d && iOptInt == 0 && (qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b((appId = c0Var.getAppId()), true)) != null) {
            com.tencent.mm.plugin.appbrand.performance.m.f(appId, "FirstRenderToGameInteractive", qualitySessionRuntimeB.f83057u, System.currentTimeMillis(), null);
        }
        String strO4 = o("ok");
        kotlin.jvm.internal.o.f(strO4, "makeReturnJson(...)");
        return strO4;
    }
}

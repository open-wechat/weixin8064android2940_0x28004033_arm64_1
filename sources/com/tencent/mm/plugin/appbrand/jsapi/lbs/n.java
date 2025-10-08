package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends q {
    private static final int CTRL_INDEX = 586;
    private static final String NAME = "enableLocationUpdateBackground";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.q, com.tencent.mm.plugin.appbrand.jsapi.lbs.l, com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    /* renamed from: G */
    public void D(t8 t8Var, JSONObject jSONObject, int i16) {
        f1 f1Var = (f1) t8Var.m(f1.class);
        this.f76645h = f1Var;
        if (f1Var instanceof g1) {
            g1 g1Var = (g1) f1Var;
            if (g1Var.f76631p && g1Var.f76632q) {
                m2.j("MicroMsg.JsApiEnableLocationUpdateBackgroundWxImp", "already in location background mode", null);
                t8Var.a(i16, o("ok"));
                return;
            }
        }
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCVoid(), m.class);
        AppBrandGlobalSystemConfig appBrandGlobalSystemConfigB = AppBrandGlobalSystemConfig.b();
        if (iPCInteger != null && iPCInteger.f64404d >= appBrandGlobalSystemConfigB.f72782f) {
            m2.s("MicroMsg.JsApiEnableLocationUpdateBackgroundWxImp", "enableLocationBackground: fail reach max concurrent background count", null);
            t8Var.a(i16, o("fail reach max concurrent background count"));
            return;
        }
        super.D(t8Var, jSONObject, i16);
        f1 f1Var2 = this.f76645h;
        if (!(f1Var2 instanceof g1)) {
            m2.s("MicroMsg.JsApiEnableLocationUpdateBackgroundWxImp", "state manager not RuntimeLocationUpdateStateManagerWxa", null);
            t8Var.a(i16, o("fail:system error"));
        } else {
            if (f1Var2 == null || !f1Var2.f76632q) {
                return;
            }
            com.tencent.mm.plugin.appbrand.backgroundrunning.t.a(t8Var, 1, 2, false);
        }
    }
}

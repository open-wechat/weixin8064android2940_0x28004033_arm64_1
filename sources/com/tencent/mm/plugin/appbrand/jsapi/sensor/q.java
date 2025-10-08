package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 491;
    public static final String NAME = "enableDeviceMotionChangeListening";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m0 m0Var = new m0(NAME);
        m mVar = new m(this, lVar, lVar, m0Var);
        if (f0.f78099e.a3()) {
            com.tencent.mm.plugin.appbrand.jsapi.file.v vVarA = m0Var.a(lVar, jSONObject, mVar, "JsApi#SensorDeviceMotion" + lVar.hashCode(), new ArrayList(Arrays.asList(11)));
            lVar.a(i16, r(vVarA.f76511b, vVarA.f76510a));
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.file.v vVarA2 = m0Var.a(lVar, jSONObject, mVar, "JsApi#SensorDeviceMotion" + lVar.hashCode(), new ArrayList(Arrays.asList(3)));
        lVar.a(i16, r(vVarA2.f76511b, vVarA2.f76510a));
    }
}

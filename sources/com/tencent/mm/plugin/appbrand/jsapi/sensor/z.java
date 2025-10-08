package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 488;
    public static final String NAME = "enableGyroscope";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m0 m0Var = new m0(NAME);
        com.tencent.mm.plugin.appbrand.jsapi.file.v vVarA = m0Var.a(lVar, jSONObject, new v(this, lVar, lVar, m0Var), "JsApi#SensorGyroscope" + lVar.hashCode(), new ArrayList(Arrays.asList(4)));
        lVar.a(i16, r(vVarA.f76511b, vVarA.f76510a));
    }
}

package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "remoteDebugInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        t8 t8VarB = pf.b((com.tencent.mm.plugin.appbrand.y) lVar);
        v0 v0Var = t8VarB instanceof com.tencent.luggage.sdk.jsapi.component.service.x ? (v0) ((com.tencent.luggage.sdk.jsapi.component.service.x) t8VarB).H0(v0.class) : null;
        if (v0Var == null) {
            return o("fail:not debug");
        }
        v0Var.i(jSONObject.toString());
        return o("ok");
    }
}

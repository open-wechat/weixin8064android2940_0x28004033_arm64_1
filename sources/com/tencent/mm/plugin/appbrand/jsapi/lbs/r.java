package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r extends u {
    private static final int CTRL_INDEX = 340;
    private static final String NAME = "enableLocationUpdate";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.u, com.tencent.mm.plugin.appbrand.jsapi.lbs.l, com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    /* renamed from: G */
    public void D(t8 t8Var, JSONObject jSONObject, int i16) {
        super.D(t8Var, jSONObject, i16);
        f1 f1Var = this.f76645h;
        if (f1Var == null || f1Var.f76632q) {
            return;
        }
        com.tencent.mm.plugin.appbrand.backgroundrunning.t.a(t8Var, 2, 2, false);
    }
}

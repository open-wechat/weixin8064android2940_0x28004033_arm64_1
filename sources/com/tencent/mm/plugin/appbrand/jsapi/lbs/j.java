package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j extends k {
    private static final int CTRL_INDEX = 587;
    private static final String NAME = "disableLocationUpdate";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.k, com.tencent.mm.plugin.appbrand.jsapi.lbs.i, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(t8 t8Var, JSONObject jSONObject, int i16) {
        super.A(t8Var, jSONObject, i16);
        f1 f1Var = this.f76644g;
        if (f1Var == null || !f1Var.f76632q) {
            return;
        }
        com.tencent.mm.plugin.appbrand.backgroundrunning.t.a(t8Var, 2, 2, false);
    }
}

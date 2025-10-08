package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l extends b {
    private static final int CTRL_INDEX = 340;
    public static final String NAME = "enableLocationUpdate";

    /* renamed from: h */
    public f1 f76645h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.AppBrand.JsApiEnableLocationUpdate", "enableLocationUpdate:%s", jSONObject);
        f1 f1Var = (f1) lVar.m(f1.class);
        this.f76645h = f1Var;
        if (f1Var == null) {
            f1 f1VarF = F(lVar);
            this.f76645h = f1VarF;
            f1VarF.n();
            lVar.o(this.f76645h);
        }
        this.f76645h.f76628m = E(lVar, jSONObject);
        String strOptString = jSONObject.optString("type", "gcj02");
        f1 f1Var2 = this.f76645h;
        f1Var2.f76629n = strOptString;
        f1Var2.f76630o = false;
        f1Var2.k(1);
        lVar.a(i16, o("ok"));
    }

    public Bundle E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        return null;
    }

    public f1 F(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return new f1(lVar);
    }
}

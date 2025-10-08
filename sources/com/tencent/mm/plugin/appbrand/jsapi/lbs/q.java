package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Bundle;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q extends l {
    private static final int CTRL_INDEX = 586;
    public static final String NAME = "enableLocationUpdateBackground";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.l
    public Bundle E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        t8 t8Var = (t8) lVar;
        Bundle bundle = new Bundle();
        String strOptString = jSONObject.optString("subKey", "");
        String appId = t8Var.getAppId();
        if (!x8.K0(strOptString)) {
            bundle.putString("smallAppKey", strOptString + "#" + appId + ";");
        }
        bundle.putBoolean("enableIndoor", jSONObject.optBoolean("enableIndoor", false));
        if (t8Var.getRuntime() != null && t8Var.getRuntime().i0() != null) {
            bundle.putString("openId", ((AppBrandSysConfigLU) t8Var.getRuntime().i0()).f28830x0);
        }
        return bundle;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.l
    public f1 F(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        return new g1((t8) lVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.l, com.tencent.mm.plugin.appbrand.jsapi.lbs.b
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void D(t8 t8Var, JSONObject jSONObject, int i16) {
        super.D(t8Var, jSONObject, i16);
        f1 f1Var = this.f76645h;
        if (!(f1Var instanceof g1)) {
            m2.s("MicroMsg.AppBrand.JsApiEnableLocationUpdateBackgroundWxa", "state manager not RuntimeLocationUpdateStateManagerWxa", null);
            t8Var.a(i16, o("fail:system error"));
            return;
        }
        g1 g1Var = (g1) f1Var;
        y0 y0Var = g1Var.f76640v;
        if (y0Var != null) {
            y0Var.c();
        }
        if (y0Var == null || !g1Var.f76632q) {
            y0Var = new y0();
        }
        g1Var.f76640v = y0Var;
        y0Var.a(t8Var.getRuntime());
        g1Var.f76633r = new o(this, g1Var, t8Var);
        r11.f pVar = g1Var.f76641w;
        if (pVar != null) {
            t8Var.getRuntime().M.c(pVar);
        }
        if (pVar == null || !g1Var.f76632q) {
            pVar = new p(this, g1Var);
        }
        t8Var.getRuntime().M.a(pVar);
        g1Var.f76641w = pVar;
        g1Var.f76632q = true;
    }
}

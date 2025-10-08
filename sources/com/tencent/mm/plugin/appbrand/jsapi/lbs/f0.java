package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Bundle;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f0 extends e0 {

    /* renamed from: h, reason: collision with root package name */
    public final y0 f76624h = new y0();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.e0
    public void E(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, cd1.a aVar) {
        this.f76624h.b(((t8) lVar).getRuntime());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.e0
    public void F(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f76624h.a(((t8) lVar).getRuntime());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.e0
    public cd1.b G(com.tencent.mm.plugin.appbrand.jsapi.l lVar, cd1.b listener) {
        t8 env = (t8) lVar;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(listener, "listener");
        AppBrandRuntime runtime = env.getRuntime();
        kotlin.jvm.internal.o.f(runtime, "getRuntime(...)");
        return new z0(runtime, listener);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.lbs.e0
    public Bundle H(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        t8 t8Var = (t8) lVar;
        Bundle bundleH = super.H(t8Var, jSONObject);
        String strOptString = jSONObject.optString("subKey", "");
        String appId = t8Var.getAppId();
        if (!x8.K0(strOptString)) {
            bundleH.putString("smallAppKey", strOptString + "#" + appId + ";");
        }
        bundleH.putBoolean("enableIndoor", jSONObject.optBoolean("enableIndoor", false));
        if (t8Var.getRuntime() != null && t8Var.getRuntime().i0() != null) {
            bundleH.putString("openId", ((AppBrandSysConfigLU) t8Var.getRuntime().i0()).f28830x0);
        }
        return bundleH;
    }
}

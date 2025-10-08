package com.tencent.mm.plugin.appbrand.ad.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g11.a0;
import g11.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1253;
    public static final String NAME = "enableSplashAdHotStart";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        c0 c0Var = (c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("isShow");
        long jOptLong = jSONObject.optLong("intervalThreshold");
        z zVar = a0.f234980c;
        k6 k6VarI0 = c0Var.I0();
        g11.e eVar = k6VarI0 == null ? null : zVar.a(k6VarI0).f234983a;
        if (eVar != null) {
            eVar.f235042w = zOptBoolean;
            eVar.f235043x = jOptLong;
            boolean z16 = x8.f182599a;
            eVar.f235041v = System.currentTimeMillis();
        }
        StringBuilder sb6 = new StringBuilder("[AppBrandSplashAd] enable ad hot start, isShow = ");
        sb6.append(zOptBoolean);
        sb6.append(", intervalThreshold = ");
        sb6.append(jOptLong);
        sb6.append(", hotStartBaselineTime = ");
        k6 k6VarI02 = c0Var.I0();
        g11.e eVar2 = k6VarI02 == null ? null : zVar.a(k6VarI02).f234983a;
        sb6.append(eVar2 != null ? Long.valueOf(eVar2.f235041v) : null);
        m2.j("MicroMsg.JsApiEnableSplashAdHotStart", sb6.toString(), null);
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, u(str, jSONObject2));
    }
}

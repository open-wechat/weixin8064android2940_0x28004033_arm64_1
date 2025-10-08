package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g11.a0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 757;
    public static final String NAME = "splashAdFirstStepViewLayoutStateChange";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        int iOptInt = jSONObject.optInt("state", -1);
        if (iOptInt != 0 && iOptInt != 1) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iOptInt == 0) {
            m2.j("MicroMsg.AppBrand.JsApiSplashAdFirstStepLayoutChange[AppBrandSplashAd]", "splashAdFirstStep, startTime:%s", Long.valueOf(jCurrentTimeMillis));
            a0.a(c0Var.I0()).f235031l = jCurrentTimeMillis;
        } else {
            m2.j("MicroMsg.AppBrand.JsApiSplashAdFirstStepLayoutChange[AppBrandSplashAd]", "splashAdFirstStep, endTime:%s", Long.valueOf(jCurrentTimeMillis));
            a0.a(c0Var.I0()).f235032m = jCurrentTimeMillis;
            m2.j("MicroMsg.AppBrand.JsApiSplashAdFirstStepLayoutChange[AppBrandSplashAd]", "splashAdFirstStep, costTime:%s", Long.valueOf(a0.a(c0Var.I0()).f235032m - a0.a(c0Var.I0()).f235031l));
        }
        c0Var.a(i16, o("ok"));
    }
}

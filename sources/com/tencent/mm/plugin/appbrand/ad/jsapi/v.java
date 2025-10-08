package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g11.a0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 758;
    public static final String NAME = "splashAdAllViewLayoutStateChange";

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
            m2.j("MicroMsg.AppBrand.JsApiSplashAdAllViewLayoutChange[AppBrandSplashAd]", "splashAdAllView, startTime:%s", Long.valueOf(jCurrentTimeMillis));
            a0.a(c0Var.I0()).f235033n = jCurrentTimeMillis;
        } else {
            m2.j("MicroMsg.AppBrand.JsApiSplashAdAllViewLayoutChange[AppBrandSplashAd]", "splashAdAllView, endTime:%s", Long.valueOf(jCurrentTimeMillis));
            a0.a(c0Var.I0()).f235034o = jCurrentTimeMillis;
            m2.j("MicroMsg.AppBrand.JsApiSplashAdAllViewLayoutChange[AppBrandSplashAd]", "splashAdAllView, costTime:%s", Long.valueOf(a0.a(c0Var.I0()).f235034o - a0.a(c0Var.I0()).f235033n));
        }
        c0Var.a(i16, o("ok"));
    }
}

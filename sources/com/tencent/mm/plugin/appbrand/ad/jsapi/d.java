package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandCloseAppBrandAdUIEvent;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.ui.wc;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 749;
    public static final String NAME = "closeSplashAd";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        wc wcVar;
        c0 c0Var = (c0) lVar;
        String strOptString = jSONObject.optString(oa.b.SOURCE, "");
        boolean zOptBoolean = jSONObject.optBoolean("animated", true);
        int iOptInt = jSONObject.optInt("closeType", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("animConfig");
        if (jSONObjectOptJSONObject != null) {
            float fOptDouble = ((float) jSONObjectOptJSONObject.optDouble("animEndX", Double.MAX_VALUE)) * z.f();
            float fOptDouble2 = ((float) jSONObjectOptJSONObject.optDouble("animEndY", Double.MAX_VALUE)) * z.f();
            float fOptDouble3 = ((float) jSONObjectOptJSONObject.optDouble("animEndHeight", Double.MAX_VALUE)) * z.f();
            if (fOptDouble == Double.MAX_VALUE || fOptDouble2 == Double.MAX_VALUE || fOptDouble3 == Double.MAX_VALUE) {
                m2.e("MicroMsg.AppBrand.JsApiCloseSplashAd[AppBrandSplashAd]", "hy: has animConfig but value invalid: %f, %f, %f", Float.valueOf(fOptDouble), Float.valueOf(fOptDouble2), Float.valueOf(fOptDouble3));
                wcVar = null;
            } else {
                wcVar = new wc(fOptDouble, fOptDouble2, fOptDouble3);
            }
        } else {
            wcVar = null;
        }
        m2.j("MicroMsg.AppBrand.JsApiCloseSplashAd[AppBrandSplashAd]", "closeSplashAd, source:%s, animated:%s, closeType: %d", strOptString, Boolean.valueOf(zOptBoolean), Integer.valueOf(iOptInt));
        if ("launch".equalsIgnoreCase(strOptString)) {
            if (c0Var.I0().f79168p2 != null) {
                c0Var.I0().f79168p2.c(zOptBoolean, strOptString, iOptInt, wcVar);
            }
        } else if ("menu".equalsIgnoreCase(strOptString)) {
            AppBrandCloseAppBrandAdUIEvent appBrandCloseAppBrandAdUIEvent = new AppBrandCloseAppBrandAdUIEvent();
            appBrandCloseAppBrandAdUIEvent.f70617g.f70632a = c0Var.getAppId();
            appBrandCloseAppBrandAdUIEvent.e();
        }
        c0Var.a(i16, o("ok"));
    }
}

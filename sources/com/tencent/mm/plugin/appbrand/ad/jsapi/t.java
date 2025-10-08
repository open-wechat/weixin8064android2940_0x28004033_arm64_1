package com.tencent.mm.plugin.appbrand.ad.jsapi;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import g11.a0;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 756;
    public static final String NAME = "showSplashAdMenu";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        boolean zOptBoolean = jSONObject.optBoolean("showMenu", false);
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        String strOptString2 = jSONObject.optString("icon", "");
        String appId = t8Var.getAppId();
        Map map = g11.j.f235055a;
        a0.b(appId).f235021b = zOptBoolean;
        a0.b(t8Var.getAppId()).f235023d = strOptString;
        a0.b(t8Var.getAppId()).f235022c = strOptString2;
        m2.j("MicroMsg.AppBrand.JsApiShowMenuAd[AppBrandSplashAd]", "showSplashAdMenu, showMenuAd:%s, title:%s, icon:%s", Boolean.valueOf(zOptBoolean), strOptString, strOptString2);
        t8Var.a(i16, o("ok"));
    }
}

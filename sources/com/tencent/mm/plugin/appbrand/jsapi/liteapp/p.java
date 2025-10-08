package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    private static final String NAME = "preloadLiteApp";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        if (jSONObject == null) {
            lVar.a(i16, o("invalid_data"));
            return;
        }
        try {
            if (!jSONObject.has("appId")) {
                lVar.a(i16, o("invalid_appId"));
                return;
            }
            String string = jSONObject.getString("appId");
            String string2 = jSONObject.has(WxaLiteAppInfo.KEY_PAGE) ? jSONObject.getString(WxaLiteAppInfo.KEY_PAGE) : "";
            Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("onlyUpdate", false));
            Boolean boolValueOf2 = Boolean.valueOf(jSONObject.optBoolean("onlyDownload", false));
            Boolean boolValueOf3 = Boolean.valueOf(jSONObject.optBoolean("onlyPreLoadBaseLib", false));
            if (!boolValueOf.booleanValue() && !boolValueOf2.booleanValue()) {
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).ld(lVar.getF139119d(), string, string2, boolValueOf3.booleanValue() ? "updateBaseLibPath" : NAME);
                return;
            }
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ia(string, null);
            lVar.a(i16, o("ok"));
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiPreloadLiteApp", e16, "", new Object[0]);
            lVar.a(i16, o("fail"));
        }
    }
}

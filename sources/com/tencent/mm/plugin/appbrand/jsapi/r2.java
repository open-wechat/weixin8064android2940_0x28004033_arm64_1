package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r2 extends f {
    private static final int CTRL_INDEX = 924;
    private static final String NAME = "addImageToFavorites";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, env is null", null);
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("url");
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddImageToFavorites", "invoke, url is empty", null);
            lVar.a(i16, o("fail:url is empty"));
        } else {
            kotlin.jvm.internal.o.d(strOptString);
            com.tencent.mm.plugin.appbrand.utils.d5.b(lVar, strOptString, null, new q2(lVar, i16, this));
        }
    }
}

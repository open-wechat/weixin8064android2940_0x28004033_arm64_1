package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class la extends f {
    public static final int CTRL_INDEX = 228;
    public static final String NAME = "openWeRunSetting";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        new JsApiOpenWeRunSetting$OpenWeRunSetting(this, lVar, i16, jSONObject != null ? jSONObject.optBoolean("checkSupport", true) : true).d();
    }
}

package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class le extends f {
    public static final int CTRL_INDEX = 445;
    public static final String NAME = "writeCommData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        new JsApiWriteCommData$WriteCommDataTask(this, lVar, i16, jSONObject).d();
    }
}

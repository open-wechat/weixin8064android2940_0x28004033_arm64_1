package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class p3 extends ge {
    public static final int CTRL_INDEX = 324;
    public static final String NAME = "addWeRunData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.ge, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject != null) {
            C(this, lVar, i16, jSONObject.optInt(TPReportKeys.Common.COMMON_STEP), true);
        } else {
            lVar.a(i16, o("fail:data is null"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddWeRunData", "data is null", null);
        }
    }
}

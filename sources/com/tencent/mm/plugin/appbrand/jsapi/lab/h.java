package com.tencent.mm.plugin.appbrand.jsapi.lab;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 558;
    public static final String NAME = "setLabInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetLabInfo", "fail:data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("labId");
        if (x8.K0(strOptString) || !jSONObject.has("enabled")) {
            m2.e("MicroMsg.JsApiSetLabInfo", "fail:labId is null or no enabled", null);
            lVar.a(i16, o("fail:invalid data"));
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiSetLabInfo$IPCSetLabInfoRequest(strOptString, jSONObject.optBoolean("enabled")), f.class, new e(this, lVar, i16));
        }
    }
}

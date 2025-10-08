package com.tencent.mm.plugin.appbrand.jsapi.pay;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x1 extends s1 {
    public static final int CTRL_INDEX = 1252;
    public static final String NAME = "requestScanPOSPay";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.pay.s1, com.tencent.mm.plugin.appbrand.jsapi.g
    public void i(oe oeVar) throws JSONException {
        JSONObject jSONObject = oeVar.f77596c;
        this.f76531e = false;
        if (jSONObject != null) {
            try {
                jSONObject.put("pay_scene", 84);
            } catch (JSONException e16) {
                int i16 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiRequestScanPOSPay", e16, "", new Object[0]);
            }
        }
        D(oeVar, 84);
    }
}

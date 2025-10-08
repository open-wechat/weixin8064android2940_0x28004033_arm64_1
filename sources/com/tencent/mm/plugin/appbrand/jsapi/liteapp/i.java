package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;
import yr.a4;

/* loaded from: classes6.dex */
public class i implements a4 {
    public i(m mVar) {
    }

    @Override // yr.a4
    public void a(String str, String str2) throws JSONException, NumberFormatException {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = jSONObject.getJSONObject("target");
            String string = jSONObject2.getString("type");
            if (string.equals("liteapp")) {
                String strOptString = jSONObject2.optString(d4.COL_ID);
                String[] strArrSplit = strOptString.split("_");
                if (strArrSplit.length == 2) {
                    long j16 = Long.parseLong(strArrSplit[0]);
                    long j17 = Long.parseLong(strArrSplit[1]);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("type", "waapp");
                    jSONObject3.put(d4.COL_ID, str);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(oa.b.SOURCE, jSONObject3);
                    jSONObject4.put("data", jSONObject.getJSONObject("data"));
                    ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).xd(j16, j17, "app.postmessage", jSONObject4);
                } else {
                    m2.e("MicroMsg.JsApiOpenLiteApp", "source id error. sourceId: %s", strOptString);
                }
            } else {
                m2.e("MicroMsg.JsApiOpenLiteApp", "target type error. type: %s", string);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiOpenLiteApp", "json exception: %s, data: %s", e16.toString(), str2);
        }
    }
}

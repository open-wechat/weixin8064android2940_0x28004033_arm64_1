package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class h0 extends k {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.k
    public void e(JSONObject jSONObject) {
        super.e(jSONObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.k
    public void f(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
        int iOptInt = jSONObject.optInt("current", 0);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            m2.j("MicroMsg.AppBrand.JsApi.OptionsPickerHandler", "showPickerView as selector, empty range", null);
            d("ok", null);
            h(new d0(this));
            return;
        }
        String[] strArr = new String[jSONArrayOptJSONArray.length()];
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            try {
                strArr[i16] = jSONArrayOptJSONArray.getString(i16);
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.AppBrand.JsApi.OptionsPickerHandler", "opt data.array, exp = %s", c4.c(e16));
                d("fail", null);
                return;
            }
        }
        h(new e0(this, strArr, iOptInt));
    }
}

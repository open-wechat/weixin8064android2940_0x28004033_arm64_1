package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandMultiOptionsPicker;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class s extends k implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f77871m = new AtomicReference();

    public s(y yVar, m mVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.k
    public void e(JSONObject jSONObject) throws JSONException {
        super.e(jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("current");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray.length() != jSONArrayOptJSONArray2.length()) {
            d("fail:invalid data", null);
            return;
        }
        if (jSONArrayOptJSONArray.length() <= 0) {
            d("ok", null);
            m2.j("MicroMsg.JsApiShowMultiPickerView", "showMultiPickerView , empty range (one-dimensional)", null);
            h(new o(this));
            return;
        }
        try {
            ke1.h[] hVarArr = new ke1.h[jSONArrayOptJSONArray.length()];
            boolean z16 = true;
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                JSONArray jSONArray = jSONArrayOptJSONArray.getJSONArray(i16);
                int i17 = jSONArrayOptJSONArray2.getInt(i16);
                int length = jSONArray.length();
                String[] strArr = new String[length];
                for (int i18 = 0; i18 < length; i18++) {
                    strArr[i18] = jSONArray.getString(i18);
                }
                hVarArr[i16] = new ke1.h(strArr, i17);
                z16 &= jSONArray.length() <= 0;
            }
            if (!z16) {
                this.f77871m.set(hVarArr);
                h(this);
            } else {
                d("ok", null);
                m2.j("MicroMsg.JsApiShowMultiPickerView", "showMultiPickerView , empty range (multi-dimensional)", null);
                h(new p(this));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiShowMultiPickerView", e16, "opt params", new Object[0]);
            d("fail:invalid data", null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.k
    public void f(JSONObject jSONObject) {
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandMultiOptionsPicker appBrandMultiOptionsPicker = (AppBrandMultiOptionsPicker) c(AppBrandMultiOptionsPicker.class);
        if (appBrandMultiOptionsPicker == null) {
            d("fail cant init view", null);
            return;
        }
        ke1.h[] hVarArr = (ke1.h[]) this.f77871m.get();
        if (hVarArr == null || hVarArr.length <= 0) {
            d("fail error data", null);
            return;
        }
        appBrandMultiOptionsPicker.a(hVarArr);
        this.f288792d.setOnResultListener(new q(this));
        this.f288792d.setOnValueUpdateListener(new r(this));
        this.f288792d.i();
    }
}

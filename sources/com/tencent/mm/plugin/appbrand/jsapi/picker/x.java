package com.tencent.mm.plugin.appbrand.jsapi.picker;

import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.widget.picker.AppBrandMultiOptionsPickerV2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class x extends k implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReference f77876m = new AtomicReference();

    public x(m mVar) {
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
            h(new t(this));
            return;
        }
        try {
            ke1.j[] jVarArr = new ke1.j[jSONArrayOptJSONArray.length()];
            boolean z16 = true;
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                JSONArray jSONArray = jSONArrayOptJSONArray.getJSONArray(i16);
                int i17 = jSONArrayOptJSONArray2.getInt(i16);
                int length = jSONArray.length();
                String[] strArr = new String[length];
                for (int i18 = 0; i18 < length; i18++) {
                    strArr[i18] = jSONArray.getString(i18);
                }
                jVarArr[i16] = new ke1.j(strArr, i17);
                z16 &= jSONArray.length() <= 0;
            }
            if (!z16) {
                this.f77876m.set(jVarArr);
                h(this);
            } else {
                d("ok", null);
                m2.j("MicroMsg.JsApiShowMultiPickerView", "showMultiPickerView , empty range (multi-dimensional)", null);
                h(new u(this));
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
    public void run() throws Resources.NotFoundException {
        AppBrandMultiOptionsPickerV2 appBrandMultiOptionsPickerV2 = (AppBrandMultiOptionsPickerV2) c(AppBrandMultiOptionsPickerV2.class);
        if (appBrandMultiOptionsPickerV2 == null) {
            d("fail cant init view", null);
            return;
        }
        ke1.j[] jVarArr = (ke1.j[]) this.f77876m.get();
        if (jVarArr == null || jVarArr.length <= 0) {
            d("fail error data", null);
            return;
        }
        appBrandMultiOptionsPickerV2.a(jVarArr);
        this.f288792d.setOnResultListener(new v(this));
        this.f288792d.setOnValueUpdateListener(new w(this));
        this.f288792d.setHeader(this.f77860h);
        this.f288792d.i();
    }
}

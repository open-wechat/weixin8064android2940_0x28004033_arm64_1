package com.tencent.mm.plugin.appbrand.jsapi.picker;

import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class y extends a {
    private static final int CTRL_INDEX = 257;
    private static final String NAME = "showMultiPickerView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.a, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject, int i16) {
        if (this.f77824g) {
            new x(null).g(this, tVar, jSONObject, i16, this.f77824g);
        } else {
            new s(this, null).g(this, tVar, jSONObject, i16, this.f77824g);
        }
    }
}

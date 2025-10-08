package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class l extends a {
    public static final int CTRL_INDEX = 84;
    public static final String NAME = "showDatePickerView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.a, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject, int i16) {
        String strOptString = jSONObject.optString("mode");
        if (FFmpegMetadataRetriever.METADATA_KEY_DATE.equals(strOptString)) {
            new e().g(this, tVar, jSONObject, i16, this.f77824g);
        } else if ("time".equals(strOptString)) {
            new k0().g(this, tVar, jSONObject, i16, this.f77824g);
        } else {
            tVar.a(i16, o("fail:invalid data"));
        }
    }
}

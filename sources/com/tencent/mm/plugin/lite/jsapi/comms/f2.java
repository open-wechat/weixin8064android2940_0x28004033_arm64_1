package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("src");
        String strOptString2 = jSONObject.optString(gl.d4.COL_LOCALID);
        if (!x8.K0(strOptString) || !x8.K0(strOptString2)) {
            ot4.d.c(new e2(this, strOptString, strOptString2), String.format(Locale.US, "JsApiGetImageInfo[%s]", strOptString), 10);
        } else {
            this.f134947f.a("invalid param");
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetAccountInfo", "invalid param", null);
        }
    }
}

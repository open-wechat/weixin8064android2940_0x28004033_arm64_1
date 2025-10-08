package m51;

import org.json.JSONException;
import org.json.JSONObject;
import zc1.k0;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 70;
    public static final String NAME = "hideKeyboard";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(jSONObject.getInt("inputId"));
        } catch (JSONException unused) {
            numValueOf = null;
        }
        k0.b(new d(this, lVar, numValueOf, i16));
    }
}

package gd;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "logInJava";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        try {
            int i17 = jSONObject.getInt(oa.b.LEVEL);
            String string = jSONObject.getString("logs");
            if (i17 == 1) {
                m2.j("MicroMsg.JsApiLogInJava", string, null);
            } else if (i17 == 2) {
                m2.s("MicroMsg.JsApiLogInJava", string, null);
            } else if (i17 == 3) {
                m2.e("MicroMsg.JsApiLogInJava", string, null);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiLogInJava", e16.toString(), null);
        }
    }
}

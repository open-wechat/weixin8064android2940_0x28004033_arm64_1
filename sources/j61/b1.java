package j61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 198;
    public static final String NAME = "setNavigationBarColor";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String strOptString;
        int i17;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        try {
            int iL = zc1.z.l(jSONObject.getString("frontColor"));
            int iL2 = zc1.z.l(jSONObject.getString("backgroundColor"));
            jSONObject.optDouble("alpha", 1.0d);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("animation");
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("duration");
                strOptString = jSONObjectOptJSONObject.optString("timingFunc");
                i17 = iOptInt;
            } else {
                strOptString = "";
                i17 = 0;
            }
            a1 a1Var = new a1(this, yVar, i16, iL2, iL, i17, strOptString);
            if ((yVar instanceof p5) || !yVar.getRuntime().o1()) {
                yVar.p(a1Var);
            } else {
                yVar.getRuntime().e1(a1Var);
            }
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            String str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
        } catch (Exception unused) {
            m2.e("MicroMsg.JsApiSetNavigationBarColor", "Color parse error", null);
            yVar.a(i16, o("fail:invalid color"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}

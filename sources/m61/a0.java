package m61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1417;
    private static final String NAME = "updateActionSheet";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        t8 t8Var = (t8) lVar;
        m2.j("Luggage.JsApiUpdateActionSheet", "updateActionSheet data:" + jSONObject, null);
        if (t8Var == null) {
            m2.s("Luggage.JsApiUpdateActionSheet", "env is null, return", null);
            return;
        }
        int iOptInt = jSONObject != null ? jSONObject.optInt(d4.COL_ID, -1) : -1;
        if (iOptInt == -1) {
            m2.s("Luggage.JsApiUpdateActionSheet", "invalid id, return", null);
            String str2 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str, jSONObject2));
            return;
        }
        kotlin.jvm.internal.o.d(jSONObject);
        String strA = ue.e.a(jSONObject, "alertText");
        m2.j("Luggage.JsApiUpdateActionSheet", "invoke, alertText: " + strA, null);
        String strOptString = jSONObject.optString("itemList");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            int length = jSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                Object obj = jSONArray.get(i17);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) obj);
            }
            t8Var.p(new z(t8Var, iOptInt, i16, this, strA, arrayList));
        } catch (Exception e17) {
            m2.e("Luggage.JsApiUpdateActionSheet", e17.getMessage(), null);
            String str4 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str = str4 != null ? str4 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var.a(i16, u(str, jSONObject3));
        }
    }
}

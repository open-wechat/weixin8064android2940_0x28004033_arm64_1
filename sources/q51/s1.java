package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class s1 extends b {
    public static final int CTRL_INDEX = 555;
    public static final String NAME = "removeMapLines";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRemoveMapLines", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiRemoveMapLines", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiRemoveMapLines", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        if (jSONObject.has("lines")) {
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.optString("lines"));
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    ((r51.n1) y2VarE).P(jSONArray.getString(i17));
                }
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiRemoveMapLines", e16, "", new Object[0]);
                lVar.a(i16, o("fail:internal error"));
                return;
            }
        }
        String strO = o("ok");
        r51.n1 n1Var = (r51.n1) y2VarE;
        n1Var.getClass();
        C(lVar, i16, strO, true, n1Var instanceof r81.h);
    }
}

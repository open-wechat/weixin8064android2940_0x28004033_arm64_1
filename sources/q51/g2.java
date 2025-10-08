package q51;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class g2 extends b {
    public static final int CTRL_INDEX = 133;
    public static final String NAME = "updateMapMarkers";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        JSONArray jSONArray;
        JSONObject jSONObject2;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.Map.JsApiUpdateMapMarkers", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.Map.JsApiUpdateMapMarkers", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.Map.JsApiUpdateMapMarkers", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        if (jSONObject.has("markers")) {
            try {
                jSONArray = new JSONArray(jSONObject.optString("markers"));
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray == null) {
                m2.e("MicroMsg.Map.JsApiUpdateMapMarkers", "markersArray is null, return", null);
                lVar.a(i16, o("fail:internal error"));
                return;
            }
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                try {
                    jSONObject2 = (JSONObject) jSONArray.get(i17);
                } catch (JSONException e16) {
                    m2.n("MicroMsg.Map.JsApiUpdateMapMarkers", e16, "", new Object[0]);
                    jSONObject2 = null;
                }
                if (jSONObject2 != null) {
                    zc1.k0.b(new r51.a0((r51.n1) y2VarE, jSONObject2.optString(d4.COL_ID), D(lVar, jSONObject, jSONObject2), (l21.d) lVar.B(l21.d.class)));
                }
            }
        }
        C(lVar, i16, o("ok"), true, ((r51.n1) y2VarE) instanceof r81.h);
    }
}

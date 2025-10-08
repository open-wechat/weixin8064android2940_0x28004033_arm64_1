package q51;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.Polyline;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class r extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "eraseMapLines";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        int i17;
        r51.w1 w1Var;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiEraseMapLines", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiEraseMapLines", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiEraseMapLines", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        if (!jSONObject.has("lines")) {
            m2.e("MicroMsg.JsApiEraseMapLines", "data has not lines info", null);
            String strO = o("fail:invalid data");
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.getClass();
            C(lVar, i16, strO, false, n1Var instanceof r81.h);
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(jSONObject.optString("lines"));
            int i18 = 0;
            while (i18 < jSONArray.length()) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i18);
                String strOptString = jSONObject2.optString(d4.COL_ID);
                if (x8.K0(strOptString)) {
                    i17 = i18;
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("point");
                    if (jSONObjectOptJSONObject != null) {
                        i17 = i18;
                        w1Var = new r51.w1(x8.F(jSONObjectOptJSONObject.optString("latitude"), 0.0d), x8.F(jSONObjectOptJSONObject.optString("longitude"), 0.0d));
                    } else {
                        i17 = i18;
                        w1Var = null;
                    }
                    if (w1Var != null) {
                        int iOptInt = jSONObject2.optInt(oa.b.INDEX, 0);
                        boolean zOptBoolean = jSONObject2.optBoolean("clear", true);
                        Polyline polyline = (Polyline) ((ConcurrentHashMap) ((r51.n1) y2VarE).S).get(strOptString);
                        if (polyline == null) {
                            m2.s("MicroMsg.Map.DefaultTencentMapView", "lineId:%s is null", strOptString);
                        } else {
                            polyline.setEraseable(zOptBoolean);
                            polyline.eraseTo(iOptInt, new LatLng(w1Var.f342354a, w1Var.f342355b));
                        }
                    }
                }
                i18 = i17 + 1;
            }
            String strO2 = o("ok");
            r51.n1 n1Var2 = (r51.n1) y2VarE;
            n1Var2.getClass();
            C(lVar, i16, strO2, true, n1Var2 instanceof r81.h);
        } catch (JSONException e16) {
            m2.o("MicroMsg.JsApiEraseMapLines", "", e16);
            String strO3 = o("fail:internal error");
            r51.n1 n1Var3 = (r51.n1) y2VarE;
            n1Var3.getClass();
            C(lVar, i16, strO3, false, n1Var3 instanceof r81.h);
        }
    }
}

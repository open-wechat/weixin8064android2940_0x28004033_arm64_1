package q51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.LatLngBounds;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class v1 extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "setMapBoundary";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        y2 y2Var;
        r51.w1 w1Var;
        r51.w1 w1Var2;
        boolean z16;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetMapBoundary", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiSetMapBoundary", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiSetMapBoundary", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        if (jSONObject.has("southwest")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("southwest");
            y2Var = y2VarE;
            w1Var = new r51.w1(jSONObjectOptJSONObject.optDouble("latitude", 0.0d), jSONObjectOptJSONObject.optDouble("longitude", 0.0d));
        } else {
            y2Var = y2VarE;
            w1Var = null;
        }
        if (jSONObject.has("northeast")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("northeast");
            w1Var2 = new r51.w1(jSONObjectOptJSONObject2.optDouble("latitude", 0.0d), jSONObjectOptJSONObject2.optDouble("longitude", 0.0d));
        } else {
            w1Var2 = null;
        }
        if (w1Var2 == null || w1Var == null) {
            m2.e("MicroMsg.JsApiSetMapBoundary", "data is invalid", null);
            lVar.a(i16, o("fail:data is invalid"));
            return;
        }
        r51.n1 n1Var = (r51.n1) y2Var;
        n1Var.getClass();
        m2.j("MicroMsg.Map.DefaultTencentMapView", NAME, null);
        if (w1Var == null || w1Var2 == null) {
            z16 = false;
        } else {
            LatLng latLng = new LatLng();
            latLng.longitude = w1Var.f342355b;
            latLng.latitude = w1Var.f342354a;
            LatLng latLng2 = new LatLng();
            latLng2.longitude = w1Var2.f342355b;
            latLng2.latitude = w1Var2.f342354a;
            n1Var.f342200e.getMap().setMapBoundary(new LatLngBounds(latLng2, latLng));
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.JsApiSetMapBoundary", "setMapBoundary success", null);
            lVar.a(i16, o("ok"));
        } else {
            m2.e("MicroMsg.JsApiSetMapBoundary", "data is invalid", null);
            lVar.a(i16, o("fail:setMapBoundary is fail"));
        }
    }
}

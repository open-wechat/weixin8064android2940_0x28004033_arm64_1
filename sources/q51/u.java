package q51;

import android.graphics.Point;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class u extends b {
    public static final int CTRL_INDEX = 893;
    public static final String NAME = "fromScreenLocation";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiFromScreenLocation", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiFromScreenLocation", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiFromScreenLocation", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            int i17 = jSONObject.getInt("x");
            int i18 = jSONObject.getInt("y");
            Point point = new Point();
            point.x = zc1.z.c(i17);
            point.y = zc1.z.c(i18);
            m2.j("MicroMsg.JsApiFromScreenLocation", "x:%d, y:%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.getClass();
            m2.j("MicroMsg.Map.DefaultTencentMapView", NAME, null);
            LatLng latLngFromScreenLocation = n1Var.f342200e.getMap().getProjection().fromScreenLocation(point);
            double latitude = latLngFromScreenLocation.getLatitude();
            double longitude = latLngFromScreenLocation.getLongitude();
            HashMap map = new HashMap();
            map.put("latitude", Double.valueOf(latitude));
            map.put("longitude", Double.valueOf(longitude));
            m2.j("MicroMsg.JsApiFromScreenLocation", "fromScreenLocation ok values:%s", map.toString());
            lVar.a(i16, r("ok", map));
        } catch (JSONException e16) {
            m2.j("MicroMsg.JsApiFromScreenLocation", "", null);
            m2.e("MicroMsg.JsApiFromScreenLocation", "parse fromScreenLocation error, exception : %s", e16);
            String strO = o("fail:internal error");
            r51.n1 n1Var2 = (r51.n1) y2VarE;
            n1Var2.getClass();
            C(lVar, i16, strO, false, n1Var2 instanceof r81.h);
        }
    }
}

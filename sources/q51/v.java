package q51;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class v extends b {
    public static final int CTRL_INDEX = 144;
    public static final String NAME = "getMapCenterLocation";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetMapCenterLocation", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiGetMapCenterLocation", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiGetMapCenterLocation", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        HashMap map = new HashMap();
        r51.n1 n1Var = (r51.n1) y2VarE;
        LatLng mapCenter = n1Var.f342200e.getMap().getMapCenter();
        double latitude = mapCenter.getLatitude();
        double longitude = mapCenter.getLongitude();
        map.put("latitude", Double.valueOf(latitude));
        map.put("longitude", Double.valueOf(longitude));
        m2.j("MicroMsg.JsApiGetMapCenterLocation", "ok, values:%s", map.toString());
        C(lVar, i16, r("ok", map), true, n1Var instanceof r81.h);
    }
}

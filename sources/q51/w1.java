package q51;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class w1 extends b {
    public static final int CTRL_INDEX = 690;
    public static final String NAME = "setMapCenterOffset";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetMapCenterOffset", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiSetMapCenterOffset", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiSetMapCenterOffset", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("offset");
            float fOptDouble = (float) jSONArray.optDouble(0, 0.5d);
            float fOptDouble2 = (float) jSONArray.optDouble(1, 0.5d);
            boolean zOptBoolean = jSONObject.optBoolean("animated", false);
            r51.n1 n1Var = (r51.n1) y2VarE;
            SoSoMapView soSoMapView = n1Var.f342200e;
            LatLng mapCenter = soSoMapView.getMap().getMapCenter();
            soSoMapView.setMapAnchor(fOptDouble, fOptDouble2);
            n1Var.D(mapCenter.getLatitude(), mapCenter.getLongitude(), -1.0f, -1.0f, -1.0f, zOptBoolean);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiSetMapCenterOffset", "parse offset err:%s", e16);
        }
        String strO = o("ok");
        r51.n1 n1Var2 = (r51.n1) y2VarE;
        n1Var2.getClass();
        C(lVar, i16, strO, true, n1Var2 instanceof r81.h);
    }
}

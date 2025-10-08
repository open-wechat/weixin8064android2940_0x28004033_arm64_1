package q51;

import android.graphics.Point;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class a2 extends b {
    public static final int CTRL_INDEX = 892;
    public static final String NAME = "toScreenLocation";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiToScreenLocation", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiToScreenLocation", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiToScreenLocation", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            double d16 = jSONObject.getDouble("longitude");
            double d17 = jSONObject.getDouble("latitude");
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.getClass();
            m2.j("MicroMsg.Map.DefaultTencentMapView", NAME, null);
            Point screenLocation = n1Var.f342200e.getMap().getProjection().toScreenLocation(new LatLng(d17, d16));
            if (screenLocation == null) {
                m2.j("MicroMsg.JsApiToScreenLocation", "toScreenLocation fail", null);
                lVar.a(i16, o("fail:point is empty"));
                return;
            }
            HashMap map = new HashMap();
            map.put("x", Integer.valueOf(zc1.z.d(screenLocation.x)));
            map.put("y", Integer.valueOf(zc1.z.d(screenLocation.y)));
            m2.j("MicroMsg.JsApiToScreenLocation", "toScreenLocation ok values:%s", map.toString());
            lVar.a(i16, r("ok", map));
        } catch (JSONException e16) {
            m2.j("MicroMsg.JsApiToScreenLocation", "", null);
            m2.e("MicroMsg.JsApiToScreenLocation", "parse toScreenLocation error, exception : %s", e16);
            String strO = o("fail:internal error");
            r51.n1 n1Var2 = (r51.n1) y2VarE;
            n1Var2.getClass();
            C(lVar, i16, strO, false, n1Var2 instanceof r81.h);
        }
    }
}

package q51;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import r51.x2;
import r51.y2;

/* loaded from: classes11.dex */
public class x extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getMapRegion";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetMapRegion", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiGetMapRegion", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiGetMapRegion", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        r51.n1 n1Var = (r51.n1) y2VarE;
        x2 x2Var = n1Var.A().f342356a;
        if (x2Var == null) {
            m2.e("MicroMsg.JsApiGetMapRegion", "visibleRegion is  null", null);
            lVar.a(i16, o("fail:visibleRegion is null"));
            return;
        }
        r51.x1 x1Var = x2Var.f342363a;
        if (x1Var == null) {
            m2.e("MicroMsg.JsApiGetMapRegion", "latLngBounds is  null", null);
            lVar.a(i16, o("fail:latLngBounds is null"));
            return;
        }
        r51.w1 w1Var = x1Var.f342361a;
        r51.w1 w1Var2 = x1Var.f342362b;
        HashMap map = new HashMap();
        if (w1Var != null) {
            map.put("latitude", Double.valueOf(w1Var.f342354a));
            map.put("longitude", Double.valueOf(w1Var.f342355b));
        }
        HashMap map2 = new HashMap();
        if (w1Var2 != null) {
            map2.put("latitude", Double.valueOf(w1Var2.f342354a));
            map2.put("longitude", Double.valueOf(w1Var2.f342355b));
        }
        HashMap map3 = new HashMap();
        map3.put("southwest", map);
        map3.put("northeast", map2);
        m2.j("MicroMsg.JsApiGetMapRegion", "getMapRegion ok, values:%s", map3.toString());
        C(lVar, i16, r("ok", map3), true, n1Var instanceof r81.h);
    }
}

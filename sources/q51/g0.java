package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class g0 extends b {
    public static final int CTRL_INDEX = 857;
    public static final String NAME = "initMapMarkerCluster";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiInitMapMarkerCluster", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiInitMapMarkerCluster", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiInitMapMarkerCluster", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("enableDefaultStyle", true);
        boolean zOptBoolean2 = jSONObject.optBoolean("zoomOnClick", true);
        int iOptInt = jSONObject.optInt("minimumClusterSize", 2);
        int iOptInt2 = jSONObject.optInt("gridSize", 60);
        m2.j("MicroMsg.JsApiInitMapMarkerCluster", "enableDefaultStyle:%b, zoomOnClick:%b, minimumClusterSize:%d, gridSize:%d", Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2), Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
        ((r51.n1) y2VarE).C(zOptBoolean, zOptBoolean2, iOptInt, iOptInt2, new d0(this, jSONObject, lVar));
        lVar.a(i16, o("ok"));
    }
}

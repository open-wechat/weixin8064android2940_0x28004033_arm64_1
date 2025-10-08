package q51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class n1 extends b {
    public static final int CTRL_INDEX = 141;
    public static final String NAME = "moveToMapLocation";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiMoveToMapLocation", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiMoveToMapLocation", "moveToMapLocation data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiMoveToMapLocation", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        if (jSONObject.has("latitude") || jSONObject.has("longitude")) {
            ((r51.n1) y2VarE).D(x8.F(jSONObject.optString("latitude"), 0.0d), x8.F(jSONObject.optString("longitude"), 0.0d), -1.0f, -1.0f, -1.0f, true);
        } else {
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.getClass();
            m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s moveToMapLocation", n1Var);
            r51.e eVar = new r51.e(n1Var);
            n1Var.f342191J = eVar;
            if (n1Var.Y != null && n1Var.X) {
                eVar.run();
                n1Var.f342191J = null;
            }
        }
        String strO = o("ok");
        r51.n1 n1Var2 = (r51.n1) y2VarE;
        n1Var2.getClass();
        C(lVar, i16, strO, true, n1Var2 instanceof r81.h);
    }
}

package q51;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class a0 extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getMapSkew";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetMapSkew", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiGetMapSkew", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiGetMapSkew", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
        } else {
            HashMap map = new HashMap();
            map.put("skew", Float.valueOf(((r51.n1) y2VarE).f342200e.getMap().getCameraPosition().getSkew()));
            m2.j("MicroMsg.JsApiGetMapSkew", "getMapSkew ok, values:%s", map.toString());
            C(lVar, i16, r("ok", map), true, ((r51.n1) y2VarE) instanceof r81.h);
        }
    }
}

package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class h extends b {
    public static final int CTRL_INDEX = 785;
    public static final String NAME = "addMapCustomLayer";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapCustomLayer", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiAddMapCustomLayer", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapCustomLayer", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
        } else {
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.m(jSONObject.optString("layerId", ""));
            C(lVar, i16, o("ok"), true, n1Var instanceof r81.h);
        }
    }
}

package q51;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class o1 extends b {
    public static final int CTRL_INDEX = 890;
    public static final String NAME = "removeMapGroundOverlay";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRemoveGroundOverlay", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiRemoveGroundOverlay", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiRemoveGroundOverlay", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            if (((r51.n1) y2VarE).N(jSONObject.getInt(d4.COL_ID))) {
                m2.j("MicroMsg.JsApiRemoveGroundOverlay", "removeGroundOverlay success", null);
                lVar.a(i16, o("ok"));
            } else {
                m2.j("MicroMsg.JsApiRemoveGroundOverlay", "removeGroundOverlay fail", null);
                lVar.a(i16, o("fail"));
            }
        } catch (JSONException e16) {
            m2.j("MicroMsg.JsApiRemoveGroundOverlay", "", null);
            m2.e("MicroMsg.JsApiRemoveGroundOverlay", "parse remove groundOverlay error, exception : %s", e16);
            String strO = o("fail:internal error");
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.getClass();
            C(lVar, i16, strO, false, n1Var instanceof r81.h);
        }
    }
}

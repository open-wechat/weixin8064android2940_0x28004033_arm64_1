package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.c3;
import r51.y2;

/* loaded from: classes11.dex */
public class g extends b {
    public static final int CTRL_INDEX = 140;
    public static final String NAME = "addMapControls";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        Object obj;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapControls", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        jSONObject.toString();
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapControls", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            if (jSONObject.has("controls")) {
                r51.n1 n1Var = (r51.n1) y2VarE;
                zc1.k0.b(new r51.j(n1Var));
                JSONArray jSONArray = new JSONArray(jSONObject.optString("controls"));
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i17);
                    r51.p1 p1Var = new r51.p1();
                    p1Var.f342287e = ((l21.e) lVar.B(l21.e.class)).Z(lVar, jSONObject2.optString("iconPath"));
                    p1Var.f342288f = jSONObject2.optBoolean("clickable");
                    p1Var.f342289g = jSONObject2.optString("data");
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("position");
                    int iJ = zc1.z.j(jSONObject3, "left", 0);
                    int iJ2 = zc1.z.j(jSONObject3, "top", 0);
                    p1Var.f342283a = iJ;
                    p1Var.f342284b = iJ2;
                    if (jSONObject3.has("width")) {
                        p1Var.f342285c = zc1.z.j(jSONObject3, "width", 0);
                    }
                    if (jSONObject3.has("height")) {
                        p1Var.f342286d = zc1.z.j(jSONObject3, "height", 0);
                    }
                    if (jSONObject2.optBoolean("clickable")) {
                        n1Var.k(p1Var, new e(this, c3.c(jSONObject), lVar), (l21.d) lVar.B(l21.d.class));
                        obj = null;
                    } else {
                        obj = null;
                        n1Var.k(p1Var, null, (l21.d) lVar.B(l21.d.class));
                    }
                }
            }
            C(lVar, i16, o("ok"), true, ((r51.n1) y2VarE) instanceof r81.h);
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiAddMapControls", "parse controls error, exception : %s", e16);
            C(lVar, i16, o("fail:internal error"), false, ((r51.n1) y2VarE) instanceof r81.h);
        }
    }
}

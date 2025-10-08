package q51;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import gl.d4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.n2;
import r51.o2;
import r51.y2;

/* loaded from: classes11.dex */
public class m extends b {
    public static final int CTRL_INDEX = 133;
    public static final String NAME = "addMapMarkers";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        JSONArray jSONArray;
        JSONObject jSONObject2;
        super.A(lVar, jSONObject, i16);
        JSONObject jSONObject3 = null;
        if (jSONObject == null) {
            m2.e("MicroMsg.Map.JsApiAddMapMarkers", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.Map.JsApiAddMapMarkers", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.Map.JsApiAddMapMarkers", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("clear", true);
        m2.j("MicroMsg.Map.JsApiAddMapMarkers", "clear:%b", Boolean.valueOf(zOptBoolean));
        if (zOptBoolean) {
            ((r51.n1) y2VarE).L();
        }
        if (jSONObject.has("markers")) {
            try {
                jSONArray = new JSONArray(jSONObject.optString("markers"));
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray == null) {
                m2.e("MicroMsg.Map.JsApiAddMapMarkers", "markersArray is null, return", null);
                lVar.a(i16, o("fail:internal error"));
                return;
            }
            int i17 = 0;
            while (i17 < jSONArray.length()) {
                try {
                    jSONObject2 = (JSONObject) jSONArray.get(i17);
                } catch (JSONException e16) {
                    m2.n("MicroMsg.Map.JsApiAddMapMarkers", e16, "", new Object[0]);
                    jSONObject2 = jSONObject3;
                }
                if (jSONObject2 != null) {
                    o2 o2VarD = D(lVar, jSONObject, jSONObject2);
                    String strOptString = jSONObject2.optString(d4.COL_ID);
                    n2 n2Var = o2VarD.f342280t;
                    if (n2Var != null) {
                        m2.j("MicroMsg.Map.JsApiAddMapMarkers", "id:%s, label:%s, joinCluster:%b, clusterId:%d", strOptString, n2Var.f342243a, Boolean.valueOf(o2VarD.f342261a), Integer.valueOf(o2VarD.f342262b));
                    }
                    if (o2VarD.f342261a) {
                        r51.n1 n1Var = (r51.n1) y2VarE;
                        if (!((n1Var.f342228s == null || n1Var.f342230t == null) ? false : true) && !n1Var.f342232u) {
                            n1Var.C(true, true, 2, 60, new l(this, jSONObject, lVar));
                        }
                    }
                    l21.d dVar = (l21.d) lVar.B(l21.d.class);
                    r51.n1 n1Var2 = (r51.n1) y2VarE;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        n1Var2.c(strOptString, o2VarD, dVar);
                    } else {
                        x3.h(new r51.n(n1Var2, strOptString, o2VarD, dVar));
                    }
                }
                i17++;
                jSONObject3 = null;
            }
        }
        C(lVar, i16, o("ok"), true, ((r51.n1) y2VarE) instanceof r81.h);
    }
}

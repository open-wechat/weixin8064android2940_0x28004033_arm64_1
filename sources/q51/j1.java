package q51;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f333144d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f333145e;

    /* renamed from: f */
    public final /* synthetic */ int f333146f;

    /* renamed from: g */
    public final /* synthetic */ m1 f333147g;

    public j1(m1 m1Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f333147g = m1Var;
        this.f333144d = lVar;
        this.f333145e = jSONObject;
        this.f333146f = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        boolean z16;
        double dOptDouble;
        JSONArray jSONArray;
        double dF;
        JSONArray jSONArray2;
        double dF2;
        m1 m1Var = this.f333147g;
        m1Var.getClass();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333144d;
        JSONObject jSONObject = this.f333145e;
        int i16 = this.f333146f;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "data is invalid, err", null);
            m1Var.F(lVar, i16, "fail:invalid data", false);
            return;
        }
        m2.j("MicroMsg.JsApiMoveMapMarkerAlong", "data:%s", jSONObject.toString());
        y2 y2VarE = m1Var.E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "mapView is null, return", null);
            m1Var.F(lVar, i16, String.format("fail:internal error %s", "mapview is null"), false);
            return;
        }
        String strOptString = jSONObject.optString("markerId");
        try {
            long jOptLong = jSONObject.optLong("duration", 0L);
            if (jOptLong == 0) {
                m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "duration is zero, err return", null);
                m1Var.F(lVar, i16, "fail:invalid data", false);
            }
            int i17 = 0;
            boolean zOptBoolean = jSONObject.optBoolean("autoRotate", false);
            if (jSONObject.has("precision")) {
                dOptDouble = jSONObject.optDouble("precision", 0.0d);
                z16 = true;
            } else {
                z16 = false;
                dOptDouble = 0.0d;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray(ConstantsKinda.INTENT_LITEAPP_PATH);
            ArrayList arrayList = new ArrayList();
            jSONArray3.length();
            while (i17 < jSONArray3.length()) {
                JSONObject jSONObjectOptJSONObject = jSONArray3.optJSONObject(i17);
                if (jSONObjectOptJSONObject == null) {
                    jSONArray2 = jSONArray3;
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("latitude");
                    if (x8.K0(strOptString2)) {
                        jSONArray = jSONArray3;
                        dF = 0.0d;
                    } else {
                        jSONArray = jSONArray3;
                        dF = x8.F(strOptString2, 0.0d);
                    }
                    String strOptString3 = jSONObjectOptJSONObject.optString("longitude");
                    if (x8.K0(strOptString3)) {
                        jSONArray2 = jSONArray;
                        dF2 = 0.0d;
                    } else {
                        jSONArray2 = jSONArray;
                        dF2 = x8.F(strOptString3, 0.0d);
                    }
                    arrayList.add(new r51.w1(dF, dF2));
                }
                i17++;
                jSONArray3 = jSONArray2;
            }
            ((r51.n1) y2VarE).E(strOptString, arrayList, jOptLong, zOptBoolean, dOptDouble, new l1(m1Var, lVar, i16, y2VarE), z16 ? new k1(m1Var, lVar, jSONObject, jSONObject.optInt("mapId", -1), strOptString) : null);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "parse data error, exception : %s", e16);
            m1Var.F(lVar, i16, String.format("fail:internal error %s", "parse json fail"), ((r51.n1) y2VarE) instanceof r81.h);
        } catch (Exception e17) {
            m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "parse data error, exception2 : %s", e17);
            m1Var.F(lVar, i16, String.format("fail:internal error %s", "parse json fail"), ((r51.n1) y2VarE) instanceof r81.h);
        }
    }
}

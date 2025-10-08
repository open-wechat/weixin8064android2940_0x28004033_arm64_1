package q51;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.v2;
import r51.y2;

/* loaded from: classes11.dex */
public class o extends b {
    public static final int CTRL_INDEX = 492;
    public static final String NAME = "addMapPolygons";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        y2 y2Var;
        y2 y2Var2;
        int[] iArr;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapPolygons", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiAddMapPolygons", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapPolygons", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            try {
                if (jSONObject.has("polygons")) {
                    r51.n1 n1Var = (r51.n1) y2VarE;
                    n1Var.M();
                    JSONArray jSONArray = new JSONArray(jSONObject.optString("polygons"));
                    int i17 = 0;
                    while (i17 < jSONArray.length()) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i17);
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray2 = new JSONArray(jSONObject2.optString("points"));
                        int i18 = 0;
                        while (i18 < jSONArray2.length()) {
                            JSONObject jSONObject3 = jSONArray2.getJSONObject(i18);
                            JSONArray jSONArray3 = jSONArray2;
                            ArrayList arrayList2 = arrayList;
                            int i19 = i17;
                            JSONObject jSONObject4 = jSONObject2;
                            JSONArray jSONArray4 = jSONArray;
                            y2 y2Var3 = y2VarE;
                            r51.n1 n1Var2 = n1Var;
                            arrayList2.add(new n(this, x8.F(jSONObject3.optString("latitude"), 0.0d), x8.F(jSONObject3.optString("longitude"), 0.0d)));
                            i18++;
                            jSONObject2 = jSONObject4;
                            arrayList = arrayList2;
                            n1Var = n1Var2;
                            jSONArray2 = jSONArray3;
                            i17 = i19;
                            jSONArray = jSONArray4;
                            y2VarE = y2Var3;
                        }
                        ArrayList arrayList3 = arrayList;
                        int i26 = i17;
                        JSONObject jSONObject5 = jSONObject2;
                        JSONArray jSONArray5 = jSONArray;
                        y2 y2Var4 = y2VarE;
                        r51.n1 n1Var3 = n1Var;
                        String strOptString = jSONObject5.optString("fillColor", "");
                        int color = Color.parseColor("#000000");
                        try {
                            color = zc1.z.l(strOptString);
                        } catch (Exception unused) {
                        }
                        String strOptString2 = jSONObject5.optString("strokeColor", "");
                        int color2 = Color.parseColor("#000000");
                        try {
                            color2 = zc1.z.l(strOptString2);
                        } catch (Exception unused2) {
                        }
                        int iJ = zc1.z.j(jSONObject5, "strokeWidth", 0);
                        int iOptInt = jSONObject5.optInt("zIndex", 0);
                        if (jSONObject5.has("dashArray")) {
                            JSONArray jSONArray6 = new JSONArray(jSONObject5.optString("dashArray"));
                            iArr = new int[jSONArray6.length()];
                            for (int i27 = 0; i27 < jSONArray6.length(); i27++) {
                                iArr[i27] = jSONArray6.getInt(i27);
                            }
                        } else {
                            iArr = null;
                        }
                        v2 v2Var = new v2();
                        ArrayList arrayList4 = new ArrayList();
                        v2Var.f342343a = arrayList4;
                        arrayList4.addAll(arrayList3);
                        v2Var.f342344b = color;
                        v2Var.f342345c = iJ;
                        v2Var.f342346d = color2;
                        v2Var.f342347e = iOptInt;
                        v2Var.f342348f = jSONObject5.optString(oa.b.LEVEL);
                        v2Var.f342349g = iArr;
                        n1Var3.s(v2Var);
                        i17 = i26 + 1;
                        n1Var = n1Var3;
                        jSONArray = jSONArray5;
                        y2VarE = y2Var4;
                    }
                    y2Var2 = y2VarE;
                } else {
                    y2Var2 = y2VarE;
                    m2.e("MicroMsg.JsApiAddMapPolygons", "data has not lines info", null);
                }
                String strO = o("ok");
                r51.n1 n1Var4 = (r51.n1) y2Var2;
                n1Var4.getClass();
                C(lVar, i16, strO, true, n1Var4 instanceof r81.h);
            } catch (Exception e16) {
                e = e16;
                m2.e("MicroMsg.JsApiAddMapPolygons", "parse lines error, exception : %s", e);
                String strO2 = o("fail:internal error");
                r51.n1 n1Var5 = (r51.n1) y2Var;
                n1Var5.getClass();
                C(lVar, i16, strO2, false, n1Var5 instanceof r81.h);
            }
        } catch (Exception e17) {
            e = e17;
            y2Var = y2VarE;
        }
    }
}

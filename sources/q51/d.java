package q51;

import android.graphics.Color;
import com.tencent.mapsdk.raster.model.Circle;
import com.tencent.mapsdk.raster.model.CircleOptions;
import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.mapsdk.raster.model.OverlayLevel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class d extends b {
    public static final int CTRL_INDEX = 135;
    public static final String NAME = "addMapCircles";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapCircles", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiAddMapCircles", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapCircles", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        try {
            if (jSONObject.has("circles")) {
                r51.n1 n1Var = (r51.n1) y2VarE;
                synchronized (n1Var.Q) {
                    Iterator it = n1Var.Q.iterator();
                    while (it.hasNext()) {
                        ((Circle) it.next()).remove();
                    }
                    n1Var.Q.clear();
                }
                JSONArray jSONArray = new JSONArray(jSONObject.optString("circles"));
                int i17 = 0;
                while (i17 < jSONArray.length()) {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i17);
                    double dF = x8.F(jSONObject2.optString("latitude"), 0.0d);
                    double dF2 = x8.F(jSONObject2.optString("longitude"), 0.0d);
                    String strOptString = jSONObject2.optString("color", "");
                    int color = Color.parseColor("#000000");
                    try {
                        color = zc1.z.l(strOptString);
                    } catch (Exception unused) {
                    }
                    String strOptString2 = jSONObject2.optString("fillColor", "");
                    int color2 = Color.parseColor("#00000000");
                    try {
                        color2 = zc1.z.l(strOptString2);
                    } catch (Exception unused2) {
                    }
                    int iOptInt = jSONObject2.optInt("radius");
                    int iH = (int) zc1.z.h(jSONObject2, "strokeWidth", 0.0f);
                    String strOptString3 = jSONObject2.optString(oa.b.LEVEL);
                    r51.n1 n1Var2 = (r51.n1) y2VarE;
                    JSONArray jSONArray2 = jSONArray;
                    CircleOptions circleOptions = new CircleOptions();
                    circleOptions.center(new LatLng(dF, dF2));
                    circleOptions.radius(iOptInt);
                    circleOptions.strokeColor(color);
                    circleOptions.strokeWidth(iH);
                    circleOptions.fillColor(color2);
                    int iY = n1Var2.y(strOptString3);
                    if (iY >= 0) {
                        circleOptions.level(iY);
                    } else {
                        circleOptions.level(OverlayLevel.OverlayLevelAboveLabels);
                    }
                    Circle circleAddCircle = n1Var2.f342200e.getMap().addCircle(circleOptions);
                    synchronized (n1Var2.Q) {
                        n1Var2.Q.add(circleAddCircle);
                    }
                    i17++;
                    jSONArray = jSONArray2;
                }
            }
            String strO = o("ok");
            r51.n1 n1Var3 = (r51.n1) y2VarE;
            n1Var3.getClass();
            C(lVar, i16, strO, true, n1Var3 instanceof r81.h);
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiAddMapCircles", "parse circles error, exception : %s", e16);
            String strO2 = o("fail:internal error");
            r51.n1 n1Var4 = (r51.n1) y2VarE;
            n1Var4.getClass();
            C(lVar, i16, strO2, false, n1Var4 instanceof r81.h);
        }
    }
}

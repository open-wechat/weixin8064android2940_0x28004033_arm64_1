package q51;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class y1 extends b {
    public static final int CTRL_INDEX = 860;
    public static final String NAME = "setMapIndoorMaskColor";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetMapIndoorMaskColor", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiSetMapIndoorMaskColor", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiSetMapIndoorMaskColor", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        String strOptString = jSONObject.optString("maskColor", "#000000");
        int color = Color.parseColor("#000000");
        try {
            color = zc1.z.l(strOptString);
        } catch (Exception unused) {
        }
        ((r51.n1) y2VarE).f342200e.getMap().setIndoorMaskColor(color);
        lVar.a(i16, o("ok"));
    }
}

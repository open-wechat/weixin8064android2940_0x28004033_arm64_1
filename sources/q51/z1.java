package q51;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mapsdk.raster.model.BitmapDescriptorFactory;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import r51.a3;
import r51.y2;

/* loaded from: classes11.dex */
public class z1 extends b {
    public static final int CTRL_INDEX = 993;
    public static final String NAME = "setMapLocMarkerIcon";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        a3 a3Var;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiSetMapLocMarkerIcon", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiSetMapLocMarkerIcon", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiSetMapLocMarkerIcon", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        String strOptString = jSONObject.optString("iconPath");
        m2.j("MicroMsg.JsApiSetMapLocMarkerIcon", "iconPath:%s", strOptString);
        if (TextUtils.isEmpty(strOptString)) {
            m2.e("MicroMsg.JsApiSetMapLocMarkerIcon", "iconPath is null, return", null);
            lVar.a(i16, o("fail:iconPath is null"));
            return;
        }
        if (!x8.K0(strOptString) && lVar.B(l21.e.class) != null) {
            String strZ = ((l21.e) lVar.B(l21.e.class)).Z(lVar, strOptString);
            l21.d dVar = (l21.d) lVar.B(l21.d.class);
            r51.n1 n1Var = (r51.n1) y2VarE;
            n1Var.getClass();
            if (dVar != null && !TextUtils.isEmpty(strZ)) {
                Bitmap bitmapB = ((xc.b) dVar).b(strZ, null, new r51.f(n1Var));
                if (bitmapB != null && (a3Var = n1Var.Y) != null && a3Var.getRealMarker() != null) {
                    n1Var.Y.getRealMarker().setIcon(BitmapDescriptorFactory.fromBitmap(bitmapB));
                    m2.j("MicroMsg.Map.DefaultTencentMapView", "setMapLocMarkerIcon success", null);
                }
            }
        }
        lVar.a(i16, o("ok"));
    }
}

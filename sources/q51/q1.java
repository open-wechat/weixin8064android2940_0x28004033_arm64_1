package q51;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tencentmap.mapsdk.maps.model.Arc;
import gl.d4;
import java.util.HashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class q1 extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "removeMapArc";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRemoveMapArc", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiRemoveMapArc", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiRemoveMapArc", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        if (!jSONObject.has(d4.COL_ID)) {
            m2.e("MicroMsg.JsApiRemoveMapArc", "id is empty", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiRemoveMapArc", "removeMapArc success", null);
        int iOptInt = jSONObject.optInt(d4.COL_ID);
        HashMap map = ((r51.n1) y2VarE).f342225q0;
        if (map.containsKey("" + iOptInt)) {
            ((Arc) map.remove("" + iOptInt)).remove();
            m2.j("MicroMsg.Map.DefaultTencentMapView", "removeMapArc success id:%d", Integer.valueOf(iOptInt));
        } else {
            m2.j("MicroMsg.Map.DefaultTencentMapView", "removeMapArc fail id:%d", Integer.valueOf(iOptInt));
        }
        lVar.a(i16, o("ok"));
    }
}

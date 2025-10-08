package q51;

import com.tencent.mapsdk.raster.model.CustomLayer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class r1 extends b {
    public static final int CTRL_INDEX = 786;
    public static final String NAME = "removeMapCustomLayer";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRemoveMapCustomLayer", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiRemoveMapCustomLayer", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiRemoveMapCustomLayer", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        String strOptString = jSONObject.optString("layerId", "");
        CustomLayer customLayer = (CustomLayer) ((ConcurrentHashMap) ((r51.n1) y2VarE).M).remove(strOptString);
        if (customLayer != null) {
            customLayer.remove();
        } else {
            m2.e("MicroMsg.Map.DefaultTencentMapView", "removeCustomLayer fail, layerId:%s", strOptString);
        }
        C(lVar, i16, o("ok"), true, ((r51.n1) y2VarE) instanceof r81.h);
    }
}

package q51;

import android.text.TextUtils;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.sdk.comps.vis.VisualLayerOptions;
import com.tencent.map.sdk.comps.vis.VisualLayerOptionsBuilder;
import com.tencent.mapsdk.raster.model.OverlayLevel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class q extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "addMapVisualLayer";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean z16;
        int iY;
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiAddMapVisualLayer", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiAddMapVisualLayer", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiAddMapVisualLayer", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        String strOptString = jSONObject.optString("layerId");
        if (TextUtils.isEmpty(strOptString)) {
            m2.e("MicroMsg.JsApiAddMapVisualLayer", "layerId is empty", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        int iOptInt = jSONObject.optInt("interval", 0);
        double dOptDouble = jSONObject.optDouble("opacity", 1.0d);
        int iOptInt2 = jSONObject.optInt("zIndex", 0);
        String strOptString2 = jSONObject.optString(oa.b.LEVEL);
        ((r51.n1) y2VarE).f342229s0 = new p(this, jSONObject, lVar);
        r51.n1 n1Var = (r51.n1) y2VarE;
        HashMap map = n1Var.f342223p0;
        if (map.containsKey("" + strOptString)) {
            m2.e("MicroMsg.Map.DefaultTencentMapView", "VisualLayer not exist, remove visualLayer id:%s first, and than add again", strOptString);
            n1Var.Q(strOptString);
        }
        m2.j("MicroMsg.Map.DefaultTencentMapView", "addMapVisualLayer id:%s", strOptString);
        VisualLayerOptionsBuilder visualLayerOptionsBuilderNewBuilder = new VisualLayerOptions(strOptString).newBuilder();
        visualLayerOptionsBuilderNewBuilder.setTimeInterval(iOptInt);
        visualLayerOptionsBuilderNewBuilder.setZIndex(iOptInt2);
        visualLayerOptionsBuilderNewBuilder.setAlpha((float) dOptDouble);
        if (TextUtils.isEmpty(strOptString2) || (iY = n1Var.y(strOptString2)) < 0) {
            visualLayerOptionsBuilderNewBuilder.setLevel(OverlayLevel.OverlayLevelAboveBuildings);
        } else {
            visualLayerOptionsBuilderNewBuilder.setLevel(iY);
        }
        VisualLayer visualLayerAddVisualLayer = n1Var.f342200e.getMap().addVisualLayer(visualLayerOptionsBuilderNewBuilder.build());
        if (visualLayerAddVisualLayer == null) {
            m2.e("MicroMsg.Map.DefaultTencentMapView", "addMapVisualLayer fail id:%s", strOptString);
            z16 = false;
        } else {
            r51.k1 k1Var = new r51.k1(n1Var, strOptString);
            visualLayerAddVisualLayer.addLayerStatusChangedListener(k1Var);
            map.put(strOptString, visualLayerAddVisualLayer);
            n1Var.f342227r0.put(strOptString, k1Var);
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.JsApiAddMapVisualLayer", "addMapVisualLayer ok", null);
            lVar.a(i16, o("ok"));
        } else {
            m2.j("MicroMsg.JsApiAddMapVisualLayer", "addMapVisualLayer fail", null);
            lVar.a(i16, o("fail"));
        }
    }
}

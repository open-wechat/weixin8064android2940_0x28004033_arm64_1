package q51;

import android.text.TextUtils;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class t extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "executeMapVisualLayerCommand";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiExecuteMapVisualLayerCommand", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiExecuteMapVisualLayerCommand", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiExecuteMapVisualLayerCommand", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        String strOptString = jSONObject.optString("layerId");
        String strOptString2 = jSONObject.optString("command");
        if (TextUtils.isEmpty(strOptString2)) {
            m2.e("MicroMsg.JsApiExecuteMapVisualLayerCommand", "command is empty", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        r51.n1 n1Var = (r51.n1) y2VarE;
        SoSoMapView soSoMapView = n1Var.f342200e;
        String strExecuteMapVisualLayerCommand = "";
        if (soSoMapView == null) {
            m2.e("MicroMsg.Map.DefaultTencentMapView", "executeMapVisualLayerCommand fail, tencentMapView null", null);
        } else {
            HashMap map = n1Var.f342223p0;
            if (map.containsKey("" + strOptString)) {
                VisualLayer visualLayer = (VisualLayer) map.get("" + strOptString);
                if (visualLayer != null) {
                    strExecuteMapVisualLayerCommand = soSoMapView.getMap().executeMapVisualLayerCommand(visualLayer, strOptString2);
                }
            } else {
                m2.e("MicroMsg.Map.DefaultTencentMapView", "executeMapVisualLayerCommand layerId not exist", null);
                strExecuteMapVisualLayerCommand = soSoMapView.getMap().executeMapVisualLayerCommand(null, strOptString2);
            }
        }
        if (TextUtils.isEmpty(strExecuteMapVisualLayerCommand) || !strExecuteMapVisualLayerCommand.contains(oa.b.SUCCESS)) {
            m2.j("MicroMsg.JsApiExecuteMapVisualLayerCommand", "executeMapVisualLayerCommand fail", null);
            lVar.a(i16, o("fail"));
        } else {
            m2.j("MicroMsg.JsApiExecuteMapVisualLayerCommand", "executeMapVisualLayerCommand ok", null);
            HashMap map2 = new HashMap();
            map2.put("data", strExecuteMapVisualLayerCommand);
            lVar.a(i16, r("ok", map2));
        }
    }
}

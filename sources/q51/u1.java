package q51;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class u1 extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "removeMapVisualLayer";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiRemoveMapVisualLayer", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiRemoveMapVisualLayer", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiRemoveMapVisualLayer", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
            return;
        }
        String strOptString = jSONObject.optString("layerId");
        if (TextUtils.isEmpty(strOptString)) {
            m2.e("MicroMsg.JsApiRemoveMapVisualLayer", "layerId is empty", null);
            lVar.a(i16, o("fail:invalid data"));
        } else if (((r51.n1) y2VarE).Q(strOptString)) {
            m2.j("MicroMsg.JsApiRemoveMapVisualLayer", "removeMapVisualLayer ok", null);
            lVar.a(i16, o("ok"));
        } else {
            m2.j("MicroMsg.JsApiRemoveMapVisualLayer", "removeMapVisualLayer fail", null);
            lVar.a(i16, o("fail"));
        }
    }
}

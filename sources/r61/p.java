package r61;

import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class p extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 64;
    private static final String NAME = "reportIDKey";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataArray");
        if (jSONArrayOptJSONArray == null) {
            lVar.a(i16, o("fail"));
            return;
        }
        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i17);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(jSONObject2.optInt(d4.COL_ID), jSONObject2.optInt("key"), jSONObject2.optInt("value"), false);
            } catch (Exception e16) {
                m2.e("MicroMsg.JsApiReportIDKey", "parse json failed : %s", e16.getMessage());
            }
        }
        lVar.a(i16, o("ok"));
    }
}

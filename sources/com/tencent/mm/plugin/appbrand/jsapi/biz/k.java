package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1514;
    private static final String NAME = "chooseBizPoi";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        int i17;
        double dOptDouble;
        if (jSONObject == null || lVar == null) {
            return;
        }
        String strOptString = jSONObject.optString("biz");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gpsInfo");
        double dOptDouble2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("latitude") : 0.0d;
        double dOptDouble3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("longitude") : 0.0d;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("gpsList");
        ArrayList arrayList = new ArrayList();
        int i18 = 0;
        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
        while (i18 < length) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.getJSONObject(i18) : null;
            double dOptDouble4 = jSONObject2 != null ? jSONObject2.optDouble("latitude") : 0.0d;
            if (jSONObject2 != null) {
                i17 = length;
                dOptDouble = jSONObject2.optDouble("longitude");
            } else {
                i17 = length;
                dOptDouble = 0.0d;
            }
            arrayList.add(new JsApiChooseBizPoi$BizPoiGpsInfo(dOptDouble4, dOptDouble));
            i18++;
            length = i17;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiChooseBizPoi$BizPoiTaskRequest(strOptString, new JsApiChooseBizPoi$BizPoiGpsInfo(dOptDouble2, dOptDouble3), arrayList), i.class, new j(lVar, i16, this));
    }
}

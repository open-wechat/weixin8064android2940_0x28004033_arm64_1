package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class yd extends f {
    public static final int CTRL_INDEX = 283;
    public static final String NAME = "traceEvent";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
        if (!com.tencent.mm.plugin.appbrand.performance.h.f((ge.n) yVar.getRuntime()) || jSONArrayOptJSONArray == null) {
            yVar.a(i16, o("fail"));
            return;
        }
        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("category");
                String strOptString2 = jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                long jOptLong = jSONObjectOptJSONObject.optLong("start");
                long jOptLong2 = jSONObjectOptJSONObject.optLong("end");
                String strOptString3 = jSONObjectOptJSONObject.optString("phase");
                String strOptString4 = jSONObjectOptJSONObject.optString("args");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString2)) {
                    com.tencent.mm.plugin.appbrand.performance.m.e(yVar.getAppId(), strOptString, strOptString2, strOptString3, jOptLong, jOptLong2, strOptString4);
                }
            }
        }
        yVar.a(i16, o("ok"));
    }
}

package k61;

import com.tencent.mm.autogen.mmdata.rpt.WALifeCycleTimeAxisItemStruct;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import com.tencent.mm.plugin.appbrand.y;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "noticePerformanceMetrics";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        y yVar = (y) lVar;
        if (yVar == null) {
            return;
        }
        if (!u1.a()) {
            yVar.a(i16, o("ok"));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("events") : null;
        if (jSONArrayOptJSONArray == null) {
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        try {
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                WALifeCycleTimeAxisItemStruct wALifeCycleTimeAxisItemStruct = new WALifeCycleTimeAxisItemStruct();
                String appId = yVar.getAppId();
                o.d(appId);
                QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(appId, true);
                o.d(qualitySessionRuntimeB);
                wALifeCycleTimeAxisItemStruct.f59031d = wALifeCycleTimeAxisItemStruct.b("InstanceId", qualitySessionRuntimeB.f83042d, true);
                String appId2 = yVar.getAppId();
                o.d(appId2);
                wALifeCycleTimeAxisItemStruct.f59032e = wALifeCycleTimeAxisItemStruct.b("Appid", appId2, true);
                wALifeCycleTimeAxisItemStruct.f59033f = jSONObjectOptJSONObject.optLong("timeStamp");
                wALifeCycleTimeAxisItemStruct.f59034g = wALifeCycleTimeAxisItemStruct.b("EventName", jSONObjectOptJSONObject.optString("eventName"), true);
                wALifeCycleTimeAxisItemStruct.f59035h = jSONObjectOptJSONObject.optLong("eventType");
                wALifeCycleTimeAxisItemStruct.f59036i = wALifeCycleTimeAxisItemStruct.b("Parent", jSONObjectOptJSONObject.optString("parent"), true);
                wALifeCycleTimeAxisItemStruct.f59037j = jSONObjectOptJSONObject.optLong("category");
                wALifeCycleTimeAxisItemStruct.f59038k = jSONObjectOptJSONObject.optLong("option");
                u1.d(wALifeCycleTimeAxisItemStruct);
            }
            yVar.a(i16, o("ok"));
        } catch (Exception e16) {
            yVar.a(i16, o("fail " + e16));
        }
    }
}

package p61;

import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Result;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f324586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f324587e;

    public g(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f324586d = lVar;
        this.f324587e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        JsApiGetRecentUsageList$Companion$Result jsApiGetRecentUsageList$Companion$Result = (JsApiGetRecentUsageList$Companion$Result) obj;
        kotlin.jvm.internal.o.d(jsApiGetRecentUsageList$Companion$Result);
        com.tencent.mm.plugin.appbrand.jsapi.l component = this.f324586d;
        kotlin.jvm.internal.o.g(component, "component");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestId", this.f324587e);
        jSONObject.put("recentUsageInfo", new JSONArray(jsApiGetRecentUsageList$Companion$Result.f77990d));
        int i16 = jsApiGetRecentUsageList$Companion$Result.f77991e;
        jSONObject.put(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i16);
        String str = jsApiGetRecentUsageList$Companion$Result.f77992f;
        String string = jSONObject.put(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, str).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        StringBuilder sb6 = new StringBuilder("******errorCode=");
        String str2 = z.f182616a;
        sb6.append(i16);
        sb6.append("\nerrorMsg=");
        sb6.append(str);
        m2.j("MicroMsg.JsApiOnGetRecentUsageListResultEvent", sb6.toString(), null);
        i iVar = new i(null);
        iVar.u(component);
        iVar.f76779f = string;
        iVar.m();
    }
}

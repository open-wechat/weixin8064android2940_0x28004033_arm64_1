package p61;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Parameter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.wcdb.core.Database;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 853;
    public static final String NAME = "getRecentUsageList";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null || jSONObject == null) {
            return;
        }
        m2.j("MicroMsg.JsApiGetRecentUsageList", "data=" + jSONObject, null);
        int iOptInt = jSONObject.optInt("count", Integer.MAX_VALUE);
        if (iOptInt < 0) {
            lVar.a(i16, o("fail:illegal count"));
            return;
        }
        int iOptInt2 = jSONObject.optInt("requestId", Integer.MAX_VALUE);
        if (iOptInt2 == Integer.MAX_VALUE) {
            lVar.a(i16, o("fail:illegal requestId"));
            return;
        }
        long jOptLong = jSONObject.optLong("lastUpdateTime", Database.DictDefaultMatchValue);
        if (jOptLong < 0) {
            lVar.a(i16, o("fail:illegal lastUpdateTime"));
        } else {
            lVar.a(i16, o("ok"));
            d0.d(z9.f182649a, new JsApiGetRecentUsageList$Companion$Parameter(iOptInt, jOptLong, iOptInt2), f.class, new g(lVar, iOptInt2));
        }
    }
}

package u51;

import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1442;
    public static final String NAME = "preFetchDNS";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        JSONArray jSONArray;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        af0.c.b("MicroMsg.JsApiPreFetchDNS", "start preFetchDNS", new Object[0]);
        if (c0Var == null || jSONObject == null || (jSONArray = jSONObject.getJSONArray("domainList")) == null) {
            return;
        }
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new b0(c0Var, i16, this, jSONArray, null), 2, null);
    }
}

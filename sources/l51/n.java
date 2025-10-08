package l51;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 222;
    private static final String NAME = "stopBeaconDiscovery";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        m2.j("MicroMsg.JsApiStopBeaconDiscovery", "stopBeaconDiscovery!", null);
        d dVar = (d) ((ConcurrentHashMap) e.f295843a).get(lVar.getAppId());
        if (dVar == null) {
            m2.e("MicroMsg.JsApiStopBeaconDiscovery", "beaconWorker is null", null);
            HashMap map = new HashMap();
            map.put("errCode", 11004);
            lVar.a(i16, r("fail:not start", map));
            return;
        }
        if (dVar.a()) {
            e.a(lVar.getAppId());
            new HashMap().put("errCode", 0);
            lVar.a(i16, o("ok"));
        } else {
            HashMap map2 = new HashMap();
            map2.put("errCode", 11004);
            lVar.a(i16, r("fail:not start", map2));
        }
        m mVar = new m(null);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("available", e.f295845c);
            jSONObject2.put("discovering", false);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiStopBeaconDiscovery", "put JSON data error : %s", e16);
        }
        m2.j("MicroMsg.JsApiStopBeaconDiscovery", "OnBeaconServiceChangedEvent %s", jSONObject2.toString());
        int componentId = lVar.getComponentId();
        mVar.p(lVar);
        mVar.f76781h = componentId;
        mVar.f76779f = jSONObject2.toString();
        mVar.m();
    }
}

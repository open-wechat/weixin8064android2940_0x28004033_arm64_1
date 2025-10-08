package e41;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v implements k41.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218444a;

    public v(t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f218444a = lVar;
    }

    @Override // k41.k
    public void a(String str, boolean z16) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218444a;
        synchronized (z.class) {
            if (lVar == null) {
                m2.e("MicroMsg.JsApiOpenBluetoothAdapter", "OnBLEConnectionStateChangedEvent dispatch fail, service is null", null);
                return;
            }
            z zVar = new z();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.remove("deviceId");
                jSONObject.put("deviceId", str);
                jSONObject.remove("connected");
                jSONObject.put("connected", z16);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiOpenBluetoothAdapter", "put JSON data error : %s", e16);
            }
            int componentId = lVar.getComponentId();
            zVar.p(lVar);
            zVar.f76781h = componentId;
            zVar.f76779f = jSONObject.toString();
            zVar.m();
            m2.j("MicroMsg.JsApiOpenBluetoothAdapter", "OnBLEConnectionStateChangedEvent %s", jSONObject.toString());
        }
    }
}

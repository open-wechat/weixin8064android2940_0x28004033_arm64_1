package e41;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w implements k41.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218445a;

    public w(t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f218445a = lVar;
    }

    @Override // k41.j
    public void a(String str, String str2, String str3, String str4) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218445a;
        if (lVar == null) {
            m2.e("MicroMsg.JsApiOpenBluetoothAdapter", "OnBLECharacteristicValueChangeEvent dispatch fail, service is null", null);
            return;
        }
        y yVar = new y();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.remove("value");
            jSONObject.put("value", str4);
            jSONObject.remove("deviceId");
            jSONObject.put("deviceId", str);
            jSONObject.remove("serviceId");
            jSONObject.put("serviceId", str2);
            jSONObject.remove("characteristicId");
            jSONObject.put("characteristicId", str3);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiOpenBluetoothAdapter", "put JSON data error : %s", e16);
        }
        int componentId = lVar.getComponentId();
        yVar.p(lVar);
        yVar.f76781h = componentId;
        yVar.f76779f = jSONObject.toString();
        yVar.m();
        m2.j("MicroMsg.JsApiOpenBluetoothAdapter", "OnBLECharacteristicValueChangeEvent %s", jSONObject.toString());
    }
}

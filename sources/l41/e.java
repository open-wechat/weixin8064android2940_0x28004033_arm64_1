package l41;

import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanResultCompat;
import com.tencent.mm.sdk.platformtools.m2;
import e41.i0;
import e41.j0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e extends x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f295647a;

    public e(i iVar) {
        this.f295647a = iVar;
    }

    @Override // l41.x
    public void a(int i16, ScanResultCompat scanResultCompat) throws JSONException {
        if (scanResultCompat == null || scanResultCompat.a() == null) {
            m2.e(this.f295647a.f295653a, "[onScanResult]result is null, err", new Object[0]);
            return;
        }
        if (!this.f295647a.f295658f.get()) {
            m2.e(this.f295647a.f295653a, "[onScanResult]not init, err", new Object[0]);
            return;
        }
        synchronized (this.f295647a) {
            i iVar = this.f295647a;
            if (iVar.f295656d == null) {
                m2.s(iVar.f295653a, "[onScanResult]may be close, err", new Object[0]);
                return;
            }
            iVar.f295666n.a(i16, scanResultCompat);
            String address = scanResultCompat.a().getAddress();
            boolean z16 = !((HashMap) this.f295647a.f295656d).containsKey(address) || g41.b.a().f235998b;
            k41.f fVar = new k41.f(scanResultCompat);
            ((HashMap) this.f295647a.f295656d).put(address, fVar);
            if (z16) {
                if (g41.b.a().f235997a > 0) {
                    synchronized (this.f295647a) {
                        List list = this.f295647a.f295660h;
                        if (list != null) {
                            ((ArrayList) list).add(fVar);
                        }
                    }
                    return;
                }
                k41.l lVar = this.f295647a.f295667o;
                if (lVar != null) {
                    com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = ((i0) lVar).f218423a;
                    if (lVar2 == null) {
                        m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "OnBluetoothAdapterStateChangeEvent dispatch fail, service is null", null);
                        return;
                    }
                    JSONArray jSONArray = new JSONArray();
                    try {
                        jSONArray.put(fVar.a());
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "put JSON data error : %s", e16);
                    }
                    j0 j0Var = new j0();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.remove("devices");
                        jSONObject.put("devices", jSONArray);
                    } catch (JSONException e17) {
                        m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "put JSON data error : %s", e17);
                    }
                    int componentId = lVar2.getComponentId();
                    j0Var.p(lVar2);
                    j0Var.f76781h = componentId;
                    j0Var.f76779f = jSONObject.toString();
                    j0Var.m();
                    if (b.f295641d) {
                        jSONObject.toString();
                    }
                }
            }
        }
    }
}

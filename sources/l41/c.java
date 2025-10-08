package l41;

import com.tencent.mm.sdk.platformtools.m2;
import e41.i0;
import e41.j0;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f295645d;

    public c(i iVar) {
        this.f295645d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        ArrayList arrayList;
        if (this.f295645d.f295657e.get()) {
            synchronized (this.f295645d) {
                arrayList = new ArrayList(this.f295645d.f295660h);
                ((ArrayList) this.f295645d.f295660h).clear();
            }
            k41.l lVar = this.f295645d.f295667o;
            if (lVar != null && arrayList.size() > 0) {
                com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = ((i0) lVar).f218423a;
                if (lVar2 == null) {
                    m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "OnBluetoothAdapterStateChangeEvent dispatch fail, service is null", null);
                } else {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            jSONArray.put(((k41.f) it.next()).a());
                        } catch (JSONException e16) {
                            m2.e("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "put JSON data error : %s", e16);
                        }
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
                    m2.j("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "OnBluetoothDeviceFoundEvent %s", jSONObject.toString());
                }
            }
            i iVar = this.f295645d;
            iVar.f295659g.postDelayed(iVar.f295661i, g41.b.a().f235997a);
        }
    }
}

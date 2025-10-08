package l51;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws JSONException {
        boolean z16;
        if (intent == null) {
            m2.j("MicroMsg.BeaconManager", "Receive intent failed", null);
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null) {
            int state = defaultAdapter.getState();
            m2.j("MicroMsg.BeaconManager", "state:%d", Integer.valueOf(state));
            boolean z17 = state == 12;
            boolean z18 = e.f295845c;
            if ((z18 && !z17) || (!z18 && z17)) {
                for (d dVar : ((ConcurrentHashMap) e.f295843a).values()) {
                    synchronized (dVar) {
                        z16 = dVar.f295839e;
                    }
                    if (z16 && !z17) {
                        dVar.a();
                    }
                    c cVar = dVar.f295838d;
                    if (cVar != null) {
                        h hVar = (h) cVar;
                        m2.j("MicroMsg.JsApiStartBeaconDiscovery", "onBluetoothStateChange:%b", Boolean.valueOf(z17));
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("available", z17);
                            jSONObject.put("discovering", false);
                        } catch (JSONException e16) {
                            m2.e("MicroMsg.JsApiStartBeaconDiscovery", "put JSON data error : %s", e16);
                        }
                        jSONObject.toString();
                        com.tencent.mm.plugin.appbrand.jsapi.l lVar = hVar.f295854c;
                        int componentId = lVar.getComponentId();
                        j jVar = hVar.f295853b;
                        jVar.p(lVar);
                        jVar.f76781h = componentId;
                        jVar.f76779f = jSONObject.toString();
                        jVar.m();
                    }
                }
            }
            e.f295845c = z17;
        }
    }
}

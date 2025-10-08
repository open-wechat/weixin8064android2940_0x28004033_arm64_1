package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.util.ArraySet;
import android.util.Pair;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

@ve0.a
/* loaded from: classes8.dex */
class e implements com.tencent.mm.ipcinvoker.i<IPCString, IPCVoid> {
    private e() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        a aVar = k0.f73476b;
        String str = ((IPCString) obj).f64406d;
        aVar.getClass();
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = null;
        m2.j("MicroMsg.AppBrandBleKeepAlive", "unregisterKeepAlive: " + str, null);
        synchronized (aVar) {
            Iterator it = ((ArraySet) aVar.f73437b).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if ((((MonitoredBluetoothDeviceInfo) pair.first).field_appId + ((MonitoredBluetoothDeviceInfo) pair.first).field_versionType + ((String) pair.second)).equals(str)) {
                    monitoredBluetoothDeviceInfo = (MonitoredBluetoothDeviceInfo) pair.first;
                    it.remove();
                }
            }
            ((ArraySet) aVar.f73438c).remove(monitoredBluetoothDeviceInfo);
        }
        rVar.a(IPCVoid.f64407d);
    }
}

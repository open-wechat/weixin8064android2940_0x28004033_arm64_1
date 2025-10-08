package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.SystemClock;
import android.util.ArraySet;
import android.util.Pair;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

@ve0.a
/* loaded from: classes8.dex */
class d implements com.tencent.mm.ipcinvoker.i<IPCString, IPCVoid> {
    private d() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo;
        final a aVar = k0.f73476b;
        String str = ((IPCString) obj).f64406d;
        aVar.getClass();
        m2.j("MicroMsg.AppBrandBleKeepAlive", "scheduleRestart: " + str, null);
        synchronized (aVar) {
            Iterator it = ((ArraySet) aVar.f73437b).iterator();
            while (true) {
                if (!it.hasNext()) {
                    monitoredBluetoothDeviceInfo = null;
                    break;
                }
                Pair pair = (Pair) it.next();
                if ((((MonitoredBluetoothDeviceInfo) pair.first).field_appId + ((MonitoredBluetoothDeviceInfo) pair.first).field_versionType + ((String) pair.second)).equals(str)) {
                    monitoredBluetoothDeviceInfo = (MonitoredBluetoothDeviceInfo) pair.first;
                    break;
                }
            }
        }
        if (monitoredBluetoothDeviceInfo != null) {
            synchronized (aVar) {
                ((ArraySet) aVar.f73438c).add(monitoredBluetoothDeviceInfo);
                ((ArraySet) aVar.f73437b).remove(new Pair(monitoredBluetoothDeviceInfo, str));
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar2 = aVar;
                    aVar2.getClass();
                    ArraySet arraySet = new ArraySet();
                    synchronized (aVar2) {
                        arraySet.addAll(aVar2.f73438c);
                        ((ArraySet) aVar2.f73438c).clear();
                    }
                    Iterator it5 = arraySet.iterator();
                    while (it5.hasNext()) {
                        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo2 = (MonitoredBluetoothDeviceInfo) it5.next();
                        m2.j("MicroMsg.AppBrandBleKeepAlive", "restart: " + monitoredBluetoothDeviceInfo2, null);
                        if (aVar2.b()) {
                            aVar2.f73436a.j(monitoredBluetoothDeviceInfo2, true);
                            synchronized (aVar2) {
                                ((ArrayList) aVar2.f73439d).add(Long.valueOf(SystemClock.elapsedRealtime()));
                            }
                        }
                    }
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.t(runnable, 5000L, null);
        }
        rVar.a(IPCVoid.f64407d);
    }
}

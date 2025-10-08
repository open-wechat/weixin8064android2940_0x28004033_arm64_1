package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class m implements de5.h {
    @Override // de5.h, de5.g
    public String getKey() {
        return "EnableMonitorBluetoothDevice#" + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var = k0.f73475a;
        u0 u0Var = u0.f73535a;
        u0Var.getClass();
        if (!u0.f73541g) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "enableMonitor, isSupportLE is false");
            return;
        }
        boolean z16 = k0.f73477c;
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "enableMonitor, curIsMonitor: " + z16);
        if (z16) {
            return;
        }
        k0.f73477c = true;
        u0Var.c(new c1() { // from class: com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.AppBrandMonitoredBluetoothDeviceServiceCore$enableMonitor$1
            @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.c1
            public final void onBluetoothStateChange(boolean z17) {
                p21.a aVar = p21.a.f323746a;
                aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onBluetoothStateChange, isOn: " + z17);
                if (!k0.f73477c) {
                    aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onBluetoothStateChange, isMonitor is false");
                    return;
                }
                if (!z17) {
                    Iterator it = ((ConcurrentHashMap) k0.f73478d).values().iterator();
                    while (it.hasNext()) {
                        k0.f73475a.m((MonitoredBluetoothDeviceInfo) it.next());
                    }
                    return;
                }
                List listF = k0.f73475a.f();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listF) {
                    if (!((MonitoredBluetoothDeviceInfo) obj).field_isBlocked) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    k0.f73475a.e((MonitoredBluetoothDeviceInfo) it5.next());
                    arrayList2.add(oh5.f0.f319900a);
                }
            }
        });
    }
}

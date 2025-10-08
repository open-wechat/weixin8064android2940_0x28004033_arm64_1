package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class l implements de5.h {
    @Override // de5.h, de5.g
    public String getKey() {
        return "DisableMonitorBluetoothDevice#" + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var = k0.f73475a;
        u0.f73535a.getClass();
        if (!u0.f73541g) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "enableMonitor, isSupportLE is false");
            return;
        }
        boolean z16 = k0.f73477c;
        p21.a.f323746a.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "disableMonitor, curIsMonitor: " + z16);
        if (z16) {
            Iterator it = ((ConcurrentHashMap) k0.f73478d).values().iterator();
            while (it.hasNext()) {
                k0.f73475a.m((MonitoredBluetoothDeviceInfo) it.next());
            }
            u0.f73535a.c(null);
            k0.f73477c = false;
        }
    }
}

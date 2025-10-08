package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class b0 implements d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f73448a = new b0();

    public static final void b(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo, boolean z16, String str) {
        v0.a(monitoredBluetoothDeviceInfo, m1.f73494g, a1.f73444a);
        if (!k0.f73475a.j(monitoredBluetoothDeviceInfo, z16) || z16) {
            return;
        }
        String field_appId = monitoredBluetoothDeviceInfo.field_appId;
        kotlin.jvm.internal.o.f(field_appId, "field_appId");
        b1 b1Var = (b1) ((ConcurrentHashMap) k0.f73479e).get(str);
        if (b1Var != null) {
            b1Var.a();
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) k0.f73481g;
        Object concurrentHashMap2 = concurrentHashMap.get(field_appId);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap();
            concurrentHashMap.put(field_appId, concurrentHashMap2);
        }
        Map map = (Map) concurrentHashMap2;
        if (map.get(str) == null) {
            map.put(str, Boolean.FALSE);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.d1
    public final void a(String deviceId, boolean z16) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onConnectStateChange, deviceId: " + deviceId + ", isConnected: " + z16);
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = (MonitoredBluetoothDeviceInfo) ((ConcurrentHashMap) k0.f73478d).get(deviceId);
        if (monitoredBluetoothDeviceInfo == null) {
            aVar.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onConnectStateChange, deviceInfo is null");
            return;
        }
        if (z16) {
            k0.f73480f.add(deviceId);
            b(monitoredBluetoothDeviceInfo, z16, deviceId);
        } else if (k0.f73480f.remove(deviceId)) {
            aVar.a("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "onConnectStateChange, maybe device away");
        } else {
            b(monitoredBluetoothDeviceInfo, z16, deviceId);
        }
    }
}

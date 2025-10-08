package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        super(0);
        this.f73443d = monitoredBluetoothDeviceInfo;
    }

    @Override // di5.a
    public Object invoke() {
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = this.f73443d;
        String str = monitoredBluetoothDeviceInfo.field_bluetoothDeviceId;
        kotlin.jvm.internal.o.d(str);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) k0.f73478d;
        concurrentHashMap.put(str, monitoredBluetoothDeviceInfo);
        d1 gattConnectListener = (d1) k0.f73482h.getValue();
        kotlin.jvm.internal.o.g(gattConnectListener, "gattConnectListener");
        u0.f73535a.getClass();
        b1 o0Var = u0.f73536b ? new o0(str, gattConnectListener) : new p0(str, gattConnectListener);
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) k0.f73479e;
        concurrentHashMap2.put(str, o0Var);
        if (!o0Var.connect()) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "doMonitor, autoConnectGatt to " + str + " fail");
            concurrentHashMap2.remove(str);
            concurrentHashMap.remove(str);
        }
        return oh5.f0.f319900a;
    }
}

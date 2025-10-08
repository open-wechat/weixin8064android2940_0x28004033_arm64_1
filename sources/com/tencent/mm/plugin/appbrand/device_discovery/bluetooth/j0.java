package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        super(0);
        this.f73473d = monitoredBluetoothDeviceInfo;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f73473d.field_bluetoothDeviceId;
        kotlin.jvm.internal.o.d(str);
        b1 b1Var = (b1) ((ConcurrentHashMap) k0.f73479e).remove(str);
        if (b1Var != null && !b1Var.disconnect()) {
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceServiceCore", "undoMonitor, disAutoConnect to " + str + " fail");
        }
        ((ConcurrentHashMap) k0.f73478d).remove(str);
        return oh5.f0.f319900a;
    }
}

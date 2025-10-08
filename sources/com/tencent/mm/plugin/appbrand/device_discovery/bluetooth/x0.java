package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

/* loaded from: classes8.dex */
public final class x0 implements r11.f {

    /* renamed from: d */
    public final /* synthetic */ r11.h f73547d;

    /* renamed from: e */
    public final /* synthetic */ MonitoredBluetoothDeviceInfo f73548e;

    public x0(r11.h hVar, MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo) {
        this.f73547d = hVar;
        this.f73548e = monitoredBluetoothDeviceInfo;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.SUSPEND == bVar) {
            y0.a(this.f73548e);
            this.f73547d.c(this);
        }
    }
}

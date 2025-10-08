package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

/* loaded from: classes3.dex */
public final class h implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f73458e;

    public h(String str, int i16) {
        this.f73457d = str;
        this.f73458e = i16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "DeleteMonitoredBluetoothDeviceInfoFor" + this.f73457d + '#' + this.f73458e + '#' + hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        k0.f73475a.c(this.f73457d, this.f73458e);
    }
}

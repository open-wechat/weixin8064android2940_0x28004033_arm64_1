package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

/* loaded from: classes8.dex */
public final class p0 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f73520a;

    /* renamed from: b, reason: collision with root package name */
    public final d1 f73521b;

    /* renamed from: c, reason: collision with root package name */
    public final String f73522c;

    public p0(String deviceId, d1 gattConnectListener) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        kotlin.jvm.internal.o.g(gattConnectListener, "gattConnectListener");
        this.f73520a = deviceId;
        this.f73521b = gattConnectListener;
        this.f73522c = "MicroMsg.AppBrand.AutoConnectGattSimpleStrategy#" + hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public void a() {
        p21.a.f323746a.a(this.f73522c, "pauseConnect");
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public void b(boolean z16) {
        p21.a.f323746a.a(this.f73522c, "resumeConnect, canReset: " + z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public boolean connect() {
        p21.a.f323746a.a(this.f73522c, "connect");
        return u0.f73535a.a(this.f73520a, this.f73521b);
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public boolean disconnect() {
        p21.a.f323746a.a(this.f73522c, "disconnect");
        return u0.f73535a.b(this.f73520a);
    }
}

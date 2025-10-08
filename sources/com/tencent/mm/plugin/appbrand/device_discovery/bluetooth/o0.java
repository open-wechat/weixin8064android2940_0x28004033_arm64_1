package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class o0 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f73508a;

    /* renamed from: b, reason: collision with root package name */
    public final d1 f73509b;

    /* renamed from: c, reason: collision with root package name */
    public final String f73510c;

    /* renamed from: d, reason: collision with root package name */
    public final n0 f73511d;

    public o0(String deviceId, d1 gattConnectListener) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        kotlin.jvm.internal.o.g(gattConnectListener, "gattConnectListener");
        this.f73508a = deviceId;
        this.f73509b = gattConnectListener;
        this.f73510c = "MicroMsg.AppBrand.AutoConnectGattRetryStrategy#" + hashCode();
        this.f73511d = new n0(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public void a() {
        p21.a aVar = p21.a.f323746a;
        aVar.a(this.f73510c, "pauseConnect");
        n0 n0Var = this.f73511d;
        n0Var.getClass();
        aVar.a(n0Var.f73506e.f73510c, "pause#gattConnectListenerWithRetry");
        n0Var.f73504c = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public void b(boolean z16) {
        p21.a aVar = p21.a.f323746a;
        aVar.a(this.f73510c, "resumeConnect, canReset: " + z16);
        n0 n0Var = this.f73511d;
        n0Var.getClass();
        aVar.a(n0Var.f73506e.f73510c, "resume#gattConnectListenerWithRetry, canReset: " + z16);
        n0Var.f73504c = false;
        if (z16) {
            aVar.a(n0Var.f73506e.f73510c, "reset#gattConnectListenerWithRetry");
            n0Var.f73502a = -1L;
            k1 k1Var = n0Var.f73503b;
            k1Var.getClass();
            aVar.a("MicroMsg.AppBrand.AutoConnectGattRetryStrategy", "reset#RetryDelayMillsResolver");
            synchronized (k1Var) {
                k1Var.f73487a = 1;
            }
        }
        di5.a aVar2 = n0Var.f73505d;
        if (aVar2 != null) {
            ((m0) aVar2).invoke();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public boolean connect() {
        p21.a aVar = p21.a.f323746a;
        aVar.a(this.f73510c, "connect");
        u0 u0Var = u0.f73535a;
        n0 n0Var = this.f73511d;
        n0Var.getClass();
        aVar.a(n0Var.f73506e.f73510c, "get#gattConnectListenerWithRetry");
        n0Var.f73502a = SystemClock.elapsedRealtime();
        return u0Var.a(this.f73508a, n0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.b1
    public boolean disconnect() {
        p21.a aVar = p21.a.f323746a;
        aVar.a(this.f73510c, "disconnect");
        boolean zB = u0.f73535a.b(this.f73508a);
        n0 n0Var = this.f73511d;
        n0Var.getClass();
        aVar.a(n0Var.f73506e.f73510c, "reset#gattConnectListenerWithRetry");
        n0Var.f73502a = -1L;
        k1 k1Var = n0Var.f73503b;
        k1Var.getClass();
        aVar.a("MicroMsg.AppBrand.AutoConnectGattRetryStrategy", "reset#RetryDelayMillsResolver");
        synchronized (k1Var) {
            k1Var.f73487a = 1;
        }
        return zB;
    }
}

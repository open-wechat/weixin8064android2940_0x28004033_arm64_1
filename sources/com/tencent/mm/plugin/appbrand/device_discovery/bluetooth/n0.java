package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class n0 implements d1 {

    /* renamed from: a */
    public volatile long f73502a = -1;

    /* renamed from: b */
    public final k1 f73503b = new k1();

    /* renamed from: c */
    public volatile boolean f73504c;

    /* renamed from: d */
    public volatile di5.a f73505d;

    /* renamed from: e */
    public final /* synthetic */ o0 f73506e;

    public n0(o0 o0Var) {
        this.f73506e = o0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.d1
    public void a(String deviceId, boolean z16) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        this.f73506e.f73509b.a(deviceId, z16);
        if (z16) {
            return;
        }
        if (30000 < SystemClock.elapsedRealtime() - this.f73502a) {
            k1 k1Var = this.f73503b;
            k1Var.getClass();
            p21.a.f323746a.a("MicroMsg.AppBrand.AutoConnectGattRetryStrategy", "reset#RetryDelayMillsResolver");
            synchronized (k1Var) {
                k1Var.f73487a = 1;
            }
        }
        m0 m0Var = new m0(this, deviceId);
        if (this.f73504c) {
            this.f73505d = m0Var;
        } else {
            m0Var.invoke();
        }
    }
}

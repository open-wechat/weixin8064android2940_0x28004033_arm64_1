package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f73489e;

    public l0(String str, n0 n0Var) {
        this.f73488d = str;
        this.f73489e = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u0 u0Var = u0.f73535a;
        n0 n0Var = this.f73489e;
        n0Var.getClass();
        p21.a.f323746a.a(n0Var.f73506e.f73510c, "get#gattConnectListenerWithRetry");
        n0Var.f73502a = SystemClock.elapsedRealtime();
        u0Var.a(this.f73488d, n0Var);
    }
}

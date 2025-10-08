package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f75610d;

    public t0(w0 w0Var) {
        this.f75610d = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0 w0Var = this.f75610d;
        m2.j(w0Var.f75620e, "run#onConnectStateChange, do disable", null);
        s.s4(w0Var, false, 1, null);
    }
}

package com.tencent.mm.plugin.appbrand.debugger.console;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f73250d = new h0();

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = r0.f73283a;
        boolean z17 = r0.f73283a;
        m2.j("MicroMsg.AppBrand.FloatConsolePrinter", "disable, curIsEnable: " + z17, null);
        if (z17) {
            r0.f73283a = false;
            r0.f73284b.c();
            r0.f73285c.b();
        }
    }
}

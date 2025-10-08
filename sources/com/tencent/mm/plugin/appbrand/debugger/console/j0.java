package com.tencent.mm.plugin.appbrand.debugger.console;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f73253d = new j0();

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = r0.f73283a;
        boolean z17 = r0.f73283a;
        m2.j("MicroMsg.AppBrand.FloatConsolePrinter", "enable, curIsEnable: " + z17, null);
        if (z17) {
            return;
        }
        r0.f73283a = true;
        r0.f73284b.d();
    }
}

package com.tencent.mm.plugin.appbrand.appstorage;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes8.dex */
public final class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f71893d;

    /* renamed from: e */
    public final /* synthetic */ String f71894e;

    /* renamed from: f */
    public final /* synthetic */ AtomicLong f71895f;

    public p0(String str, String str2, AtomicLong atomicLong) {
        this.f71893d = str;
        this.f71894e = str2;
        this.f71895f = atomicLong;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.nfc.j.CTRL_INDEX, 252);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTempFileCleaner", "lruPruneAppDirTempFiles timeout! " + this.f71893d + " deletePath " + this.f71894e, null);
        ((rd5.t0) rd5.t0.f344539d).p(new o0(this.f71894e, this.f71893d, this.f71895f));
    }
}

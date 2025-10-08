package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.w6;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes8.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f71888e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f71889f;

    public o0(String str, String str2, AtomicLong atomicLong) {
        this.f71887d = str;
        this.f71888e = str2;
        this.f71889f = atomicLong;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = r0.f71906a;
        String str = this.f71887d;
        if (q0Var.a(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTempFileCleaner", "lruPruneAppDirTempFiles timeout but locked " + this.f71888e, null);
        } else {
            if (!w6.g(str, true)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandTempFileCleaner", "lruPruneAppDirTempFiles timeout delete failed", null);
                return;
            }
            this.f71889f.compareAndSet(-1L, 0L);
            com.tencent.mm.plugin.appbrand.jsapi.file.g.f76284a.c(this.f71888e, "temp", 0L, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandTempFileCleaner", "lruPruneAppDirTempFiles timeout delete success", null);
        }
    }
}

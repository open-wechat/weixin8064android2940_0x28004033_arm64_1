package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes8.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f139220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f139221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f139222f;

    public b0(String str, String str2, AtomicLong atomicLong) {
        this.f139220d = str;
        this.f139221e = str2;
        this.f139222f = atomicLong;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = e0.f139232a;
        String str = this.f139220d;
        if (d0Var.a(str)) {
            m2.s("MicroMsg.MagicBrushTempFileCleaner", "lruPruneMagicDirTempFiles timeout but locked " + this.f139221e, null);
        } else {
            if (!w6.g(str, true)) {
                m2.s("MicroMsg.MagicBrushTempFileCleaner", "lruPruneMagicDirTempFiles timeout delete failed", null);
                return;
            }
            this.f139222f.compareAndSet(-1L, 0L);
            x.f139270a.d(this.f139221e, "temp", 0L, true);
            m2.j("MicroMsg.MagicBrushTempFileCleaner", "lruPruneMagicDirTempFiles timeout delete success", null);
        }
    }
}

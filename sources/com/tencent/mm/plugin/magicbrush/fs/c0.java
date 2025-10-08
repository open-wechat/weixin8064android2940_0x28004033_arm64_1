package com.tencent.mm.plugin.magicbrush.fs;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicLong;
import rd5.t0;

/* loaded from: classes8.dex */
public final class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f139224d;

    /* renamed from: e */
    public final /* synthetic */ String f139225e;

    /* renamed from: f */
    public final /* synthetic */ AtomicLong f139226f;

    public c0(String str, String str2, AtomicLong atomicLong) {
        this.f139224d = str;
        this.f139225e = str2;
        this.f139226f = atomicLong;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bv4.m mVarC = n0.c(y33.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y33.i.J7((y33.i) mVarC, "MagicTempFileClearTimeout", 1, null, 1.0f, 4, null);
        m2.s("MicroMsg.MagicBrushTempFileCleaner", "lruPruneMagicDirTempFiles timeout! " + this.f139224d + " deletePath " + this.f139225e, null);
        ((t0) t0.f344539d).p(new b0(this.f139225e, this.f139224d, this.f139226f));
    }
}

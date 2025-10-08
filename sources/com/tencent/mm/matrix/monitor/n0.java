package com.tencent.mm.matrix.monitor;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f64779d = new n0();

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.MemoryReportProcRecycleApplier", "set shouldAbort = false", null);
        p0.f64784a = false;
    }
}

package com.tencent.mm.plugin.appbrand.debugger.console;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes14.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f73239d;

    public f(g gVar) {
        this.f73239d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jElapsedRealtime = this.f73239d.f73245d - SystemClock.elapsedRealtime();
        m2.j("MicroMsg.AppBrand.ConsoleDebugLogImpl", "run#flushLogBufferTask, remainDelayTime: " + jElapsedRealtime, null);
        if (jElapsedRealtime <= 0) {
            g.a(this.f73239d);
            return;
        }
        g gVar = this.f73239d;
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        gVar.f73246e = t0Var.t(this, jElapsedRealtime, null);
    }
}

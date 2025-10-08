package com.tencent.mm.feature.performance.scheduler;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f63729d;

    public a(c cVar) {
        this.f63729d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BgScheduler", "check for every 30min", null);
        c.aa(this.f63729d);
        u0 u0Var = t0.f344539d;
        long millis = TimeUnit.MINUTES.toMillis(30L);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.w(this, millis, null);
    }
}

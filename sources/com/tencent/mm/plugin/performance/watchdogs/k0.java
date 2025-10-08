package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.PssInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l0 f144271d;

    public k0(l0 l0Var) {
        this.f144271d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MemInfo memInfo = new MemInfo(null, null, null, null, null, null, PssInfo.f34526s.b(), null, 191, null);
        memInfo.f34509d = System.currentTimeMillis() - jCurrentTimeMillis;
        m2.e("MicroMsg.NativeOOMMonitor", "OOM mem info " + memInfo, null);
        if (this.f144271d.j(memInfo)) {
            l0 l0Var = this.f144271d;
            if (!(l0Var.f144302a >= 20)) {
                l0Var.l(memInfo);
                ol0.c.a(me3.e.f304468d, true, 300, null, 4, null);
                rd5.u0 u0Var = rd5.t0.f344539d;
                long millis = this.f144271d.f144302a < 10 ? TimeUnit.SECONDS.toMillis(10L) : TimeUnit.SECONDS.toMillis(30L);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(this, millis, null);
                return;
            }
        }
        if (!this.f144271d.j(memInfo)) {
            m2.j("MicroMsg.NativeOOMMonitor", "memory reduced to a reasonable level, reset", null);
            l0 l0Var2 = this.f144271d;
            l0Var2.f144275b = false;
            l0Var2.f();
            return;
        }
        this.f144271d.e();
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        j0 j0Var = new j0(this.f144271d);
        long millis2 = TimeUnit.MINUTES.toMillis(30L);
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        t0Var2.w(j0Var, millis2, null);
    }
}

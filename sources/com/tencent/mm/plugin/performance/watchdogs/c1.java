package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes11.dex */
public class c1 implements com.tencent.mm.matrix.dice.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThreadWatchDog f144230d;

    public c1(ThreadWatchDog threadWatchDog) {
        this.f144230d = threadWatchDog;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return 0L;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        this.f144230d.isSensitiveMode = true;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return "MicroMsg.ThreadWatchDog-sensitive";
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        long jSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_diagnostic_pthread_hook_sensitive_rate, 2);
        if (jSa == 0) {
            jSa = -1;
        }
        return 1.0d / jSa;
    }
}

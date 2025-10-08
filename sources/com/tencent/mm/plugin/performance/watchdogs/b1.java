package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b1 implements com.tencent.mm.matrix.dice.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThreadWatchDog f144227d;

    public b1(ThreadWatchDog threadWatchDog) {
        this.f144227d = threadWatchDog;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return 0L;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        m2.j("MicroMsg.ThreadWatchDog", "enable trigger pthread hook", null);
        this.f144227d.enableTriggerPthreadHook = true;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return "MicroMsg.ThreadWatchDog";
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        return 1.0d / ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_diagnostic_pthread_hook_auto_trigger_rate_denominator_v2, 5);
    }
}

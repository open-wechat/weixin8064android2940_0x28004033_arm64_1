package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes11.dex */
public class d0 implements com.tencent.mm.matrix.dice.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f144232d;

    public d0(b0 b0Var) {
        this.f144232d = b0Var;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return 0L;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        this.f144232d.f144220u = true;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return "MicroMsg.MemoryWatchDog";
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        return 1.0d / pg.a.d(iw1.d0.clicfg_diagnostic_memory_hook_auto_trigger_rate_denominator, -1L);
    }
}

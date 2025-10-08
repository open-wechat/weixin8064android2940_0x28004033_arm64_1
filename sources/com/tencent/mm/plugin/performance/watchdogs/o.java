package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes6.dex */
public final class o implements com.tencent.matrix.lifecycle.k {

    /* renamed from: d, reason: collision with root package name */
    public de5.c f144301d;

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        de5.c cVar = this.f144301d;
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        rd5.u0 u0Var = rd5.t0.f344539d;
        n nVar = n.f144297d;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f144301d = t0Var.t(nVar, 5000L, null);
    }
}

package com.tencent.mm.plugin.finder.activity.poi.uic;

/* loaded from: classes2.dex */
public final class g1 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f96239a;

    public g1(m1 m1Var) {
        this.f96239a = m1Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m1 m1Var = this.f96239a;
        if (!m1Var.A || m1Var.F <= 0) {
            return;
        }
        m1Var.E = System.currentTimeMillis();
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        m1 m1Var = this.f96239a;
        if (!m1Var.A || m1Var.E <= 0) {
            return;
        }
        m1Var.B4();
    }
}

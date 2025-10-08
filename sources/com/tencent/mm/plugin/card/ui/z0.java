package com.tencent.mm.plugin.card.ui;

/* loaded from: classes3.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f90082d;

    public z0(a1 a1Var) {
        this.f90082d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f90082d;
        a1Var.f89549a.finish();
        a1Var.f89549a.overridePendingTransition(0, 0);
    }
}

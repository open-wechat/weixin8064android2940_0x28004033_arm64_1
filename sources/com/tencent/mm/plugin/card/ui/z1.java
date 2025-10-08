package com.tencent.mm.plugin.card.ui;

/* loaded from: classes3.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f90083d;

    public z1(a2 a2Var) {
        this.f90083d = a2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a2 a2Var = this.f90083d;
        a2Var.f89550a.finish();
        a2Var.f89550a.overridePendingTransition(0, 0);
    }
}

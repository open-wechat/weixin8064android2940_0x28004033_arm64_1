package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f81647d;

    public i5(j5 j5Var, w1 w1Var) {
        this.f81647d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var = this.f81647d;
        if (w1Var != null) {
            w1Var.setVisibility(8);
            w1Var.j();
        }
    }
}

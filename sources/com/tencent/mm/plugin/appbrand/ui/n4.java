package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class n4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v4 f84647d;

    public n4(v4 v4Var) {
        this.f84647d = v4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v4 v4Var = this.f84647d;
        if (v4Var.Q) {
            return;
        }
        v4Var.T = true;
        v4Var.N.setVisibility(0);
        v4Var.H.f();
    }
}

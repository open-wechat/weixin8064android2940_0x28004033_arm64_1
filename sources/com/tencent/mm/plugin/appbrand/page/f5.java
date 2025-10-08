package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class f5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k5 f81522d;

    public f5(k5 k5Var) {
        this.f81522d = k5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k5 k5Var = this.f81522d;
        if (k5Var.f81712d) {
            k5Var.f81709a.setAnimationEnabled(false);
        }
        k5Var.f81709a.a();
    }
}

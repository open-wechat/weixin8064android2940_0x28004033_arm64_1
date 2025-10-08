package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f86186d;

    public f3(t3 t3Var) {
        this.f86186d = t3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        t3 t3Var = this.f86186d;
        if (t3Var.f86416t && 1 == t3Var.f86410n) {
            t3.w(t3Var);
        } else {
            t3Var.z();
        }
    }
}

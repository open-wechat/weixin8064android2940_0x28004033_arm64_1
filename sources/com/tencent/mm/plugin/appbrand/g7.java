package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class g7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e7 f73755d;

    public g7(e7 e7Var) {
        this.f73755d = e7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f73755d.f73563f.f80219b) {
            return;
        }
        y5.a(6, this.f73755d.f73565h.a0());
        this.f73755d.f73565h.X0(null, "updatedCommLibVersionInLaunch");
    }
}

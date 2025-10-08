package com.tencent.mm.feature.lite;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f63308d;

    public q(r rVar) {
        this.f63308d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i40.f0 f0Var = this.f63308d.f63310d;
        if (f0Var != null) {
            f0Var.fail();
        }
    }
}

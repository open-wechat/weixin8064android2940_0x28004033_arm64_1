package com.tencent.mm.feature.lite;

/* loaded from: classes12.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f63196d;

    public b0(c0 c0Var) {
        this.f63196d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i40.f0 f0Var = this.f63196d.f63201b;
        if (f0Var != null) {
            f0Var.fail();
        }
    }
}

package com.tencent.mm.plugin.appbrand.floatball;

import android.os.Handler;

/* loaded from: classes8.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f73684d;

    public i1(l1 l1Var) {
        this.f73684d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f73684d;
        int iW2 = l1Var.w2();
        Handler handler = l1Var.f73695x;
        if (handler != null) {
            handler.post(new h1(this, iW2));
        }
    }
}

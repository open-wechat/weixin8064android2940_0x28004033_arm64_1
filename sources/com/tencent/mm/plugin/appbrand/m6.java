package com.tencent.mm.plugin.appbrand;

import android.os.Looper;

/* loaded from: classes8.dex */
public class m6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l6 f80797d;

    public m6(l6 l6Var) {
        this.f80797d = l6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper mainLooper = Looper.getMainLooper();
        Looper looperMyLooper = Looper.myLooper();
        l6 l6Var = this.f80797d;
        if (mainLooper == looperMyLooper && !Looper.myQueue().isIdle()) {
            l6Var.f79356d.f1(this);
        } else {
            l6Var.f79356d.p0(true);
            l6Var.d();
        }
    }
}

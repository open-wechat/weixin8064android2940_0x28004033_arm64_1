package com.tencent.mm.plugin.appbrand;

/* loaded from: classes7.dex */
public class g5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f73753d;

    public g5(j5 j5Var) {
        this.f73753d = j5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime activeRuntime = this.f73753d.getActiveRuntime();
        if (activeRuntime != null) {
            activeRuntime.L();
        }
    }
}

package com.tencent.mm.plugin.appbrand;

/* loaded from: classes7.dex */
public class h5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f73835d;

    public h5(j5 j5Var) {
        this.f73835d = j5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime activeRuntime = this.f73835d.getActiveRuntime();
        if (activeRuntime != null) {
            activeRuntime.I();
        }
    }
}

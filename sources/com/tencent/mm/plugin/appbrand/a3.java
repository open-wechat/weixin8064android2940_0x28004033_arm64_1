package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f70560d;

    public a3(b3 b3Var) {
        this.f70560d = b3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandRuntime appBrandRuntime = this.f70560d.f72350f;
        if (appBrandRuntime.U) {
            appBrandRuntime.d0().setActuallyVisible(true);
        } else {
            appBrandRuntime.M.a(new z2(this));
        }
    }
}

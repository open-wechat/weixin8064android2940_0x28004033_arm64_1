package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class x4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Exception f86871d;

    public x4(AppBrandRuntimeContainer appBrandRuntimeContainer, Exception exc) {
        this.f86871d = exc;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        throw this.f86871d;
    }
}

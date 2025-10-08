package com.tencent.mm.plugin.appbrand;

import android.content.res.Configuration;
import android.util.SparseIntArray;

/* loaded from: classes8.dex */
public class q5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Configuration f82639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntimeContainerWC f82640e;

    public q5(AppBrandRuntimeContainerWC appBrandRuntimeContainerWC, Configuration configuration) {
        this.f82640e = appBrandRuntimeContainerWC;
        this.f82639d = configuration;
    }

    @Override // java.lang.Runnable
    public void run() {
        SparseIntArray sparseIntArray = AppBrandRuntimeContainerWC.B;
        this.f82640e.c0(this.f82639d);
    }
}

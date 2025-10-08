package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public class s7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f83362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f83363e;

    public s7(k6 k6Var, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f83363e = k6Var;
        this.f83362d = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public void run() {
        k6.d2(this.f83362d);
    }
}

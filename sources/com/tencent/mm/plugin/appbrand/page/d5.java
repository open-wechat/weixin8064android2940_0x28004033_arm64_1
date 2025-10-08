package com.tencent.mm.plugin.appbrand.page;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;

/* loaded from: classes8.dex */
public class d5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ne.s1 f81482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f81483e;

    public d5(l5 l5Var, ne.s1 s1Var, AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl) {
        this.f81482d = s1Var;
        this.f81483e = appServiceSkylineExtensionImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        ne.s1 s1Var = this.f81482d;
        ke.z1 z1Var = s1Var.f310641i;
        kotlin.jvm.internal.o.d(z1Var);
        if (z1Var.f288757r) {
            return;
        }
        s1Var.s(this.f81483e);
    }
}

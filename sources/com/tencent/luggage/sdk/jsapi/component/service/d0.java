package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f28906d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Class f28907e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f28908f;

    public d0(z zVar, long j16, Class cls) {
        this.f28908f = zVar;
        this.f28906d = j16;
        this.f28907e = cls;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandCommonBindingJni appBrandCommonBindingJni = this.f28908f.f29066f.f28912a;
        if (appBrandCommonBindingJni != null) {
            appBrandCommonBindingJni.notifyPostRuntimeReady(this.f28906d, this.f28907e);
        }
    }
}

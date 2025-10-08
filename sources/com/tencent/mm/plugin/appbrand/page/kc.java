package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class kc implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nc f81719a;

    public kc(nc ncVar) {
        this.f81719a = ncVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        nc ncVar = this.f81719a;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "injectEnvFields, evaluate assignWxConfig end, hash=%d", Integer.valueOf(ncVar.f81825d.hashCode()));
        ncVar.f81825d.C.f81857c = System.currentTimeMillis();
    }
}

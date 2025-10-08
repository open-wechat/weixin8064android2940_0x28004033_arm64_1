package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class lc implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f81749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nc f81750b;

    public lc(nc ncVar, long j16) {
        this.f81750b = ncVar;
        this.f81749a = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        boolean z16 = Boolean.parseBoolean((String) obj);
        nc ncVar = this.f81750b;
        if (z16) {
            oc ocVar = ncVar.f81825d.C;
            ocVar.f81856b = this.f81749a;
            ocVar.f81857c = System.currentTimeMillis();
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(ncVar.f81825d.hashCode());
        pc pcVar = ncVar.f81825d;
        oc ocVar2 = pcVar.C;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPPageViewRenderer", "injectEnvFields, evaluate onWxConfigReady end, applied=%b, hash=%d, reportWxConfigInjectEnd cost=%dms", boolValueOf, numValueOf, Long.valueOf(ocVar2.f81857c - ocVar2.f81856b));
        oc ocVar3 = pcVar.C;
        pcVar.g0(ocVar3.f81855a, ocVar3.f81856b, ocVar3.f81857c);
    }
}

package com.tencent.mm.plugin.appbrand;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class y8 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f86907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8 f86908b;

    public y8(t8 t8Var, long j16) {
        this.f86908b = t8Var;
        this.f86907a = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        boolean z16 = Boolean.parseBoolean((String) obj);
        t8 t8Var = this.f86908b;
        if (z16) {
            z8 z8Var = t8Var.f83772J;
            z8Var.f86934b = this.f86907a;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            z8Var.f86935c = System.currentTimeMillis();
            t8Var.f83772J.f86936d = null;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(t8Var.hashCode());
        z8 z8Var2 = t8Var.f83772J;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "notifyWxConfigReadyIfNeed end by evaluateJavascript, applied=%b, hash=%d, reportWxConfigInjectEnd cost=%dms", boolValueOf, numValueOf, Long.valueOf(z8Var2.f86935c - z8Var2.f86934b));
        z8 z8Var3 = t8Var.f83772J;
        t8Var.E0(z8Var3.f86933a, z8Var3.f86934b, z8Var3.f86935c, z8Var3.f86936d);
    }
}

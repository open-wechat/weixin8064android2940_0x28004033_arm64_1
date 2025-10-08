package com.tencent.mm.plugin.appbrand;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class w8 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f85689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f85690b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8 f85691c;

    public w8(t8 t8Var, long j16, String str) {
        this.f85691c = t8Var;
        this.f85689a = j16;
        this.f85690b = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f85689a;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis - j16);
        t8 t8Var = this.f85691c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandService", "injectConfig end by evaluateJavascript, cost=%dms, hash=%d", lValueOf, Integer.valueOf(t8Var.hashCode()));
        z8 z8Var = new z8(null);
        t8Var.f83772J = z8Var;
        z8Var.f86933a = this.f85690b;
        z8Var.f86934b = j16;
        z8Var.f86935c = jCurrentTimeMillis;
        z8Var.f86936d = null;
    }
}

package com.tencent.mm.plugin.appbrand.launching;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ di5.l f80351d;

    /* renamed from: e */
    public final /* synthetic */ w1 f80352e;

    /* renamed from: f */
    public final /* synthetic */ long f80353f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(di5.l lVar, w1 w1Var, long j16) {
        super(0);
        this.f80351d = lVar;
        this.f80352e = w1Var;
        this.f80353f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.appcache.p7.e();
        this.f80351d.invoke(com.tencent.mm.plugin.appbrand.appcache.p7.b());
        StringBuilder sb6 = new StringBuilder("task(");
        sb6.append(this.f80352e.hashCode());
        sb6.append(") WxaCommLibRuntimeReader.loadOrFallback cost[");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f80353f);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeLaunchConditionForCommLib", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}

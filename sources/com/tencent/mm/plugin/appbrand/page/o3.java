package com.tencent.mm.plugin.appbrand.page;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public class o3 implements com.tencent.mm.plugin.appbrand.jsapi.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f81839a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qd f81840b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f81841c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f81842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q4 f81843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81844f;

    public o3(g3 g3Var, long j16, qd qdVar, String str, u2 u2Var, q4 q4Var) {
        this.f81844f = g3Var;
        this.f81839a = j16;
        this.f81840b = qdVar;
        this.f81841c = str;
        this.f81842d = u2Var;
        this.f81843e = q4Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z
    public void onReady() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - this.f81839a);
        g3 g3Var = this.f81844f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateToNext, onReady cost[%dms], appId[%s] type[%s], url[%s]", lValueOf, g3Var.getAppId(), this.f81840b, this.f81841c);
        this.f81842d.getCurrentPageView().u0(this);
        q4 q4Var = this.f81843e;
        g3Var.removeCallbacks(q4Var);
        g3Var.post(q4Var);
        g3Var.J();
    }
}

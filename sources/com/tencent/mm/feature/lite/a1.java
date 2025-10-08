package com.tencent.mm.feature.lite;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class a1 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f63191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f63192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f63194h;

    public a1(i iVar, String str, int i16, long j16, String str2) {
        this.f63194h = iVar;
        this.f63190d = str;
        this.f63191e = i16;
        this.f63192f = j16;
        this.f63193g = str2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Integer numValueOf = Integer.valueOf(this.f63191e);
        Long lValueOf = Long.valueOf(this.f63192f);
        String str = this.f63190d;
        String str2 = this.f63193g;
        m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp onActivityDestroyed, appId:%s, engineId:%s, appUuid:%s, page:%s", str, numValueOf, lValueOf, str2);
        this.f63194h.Fd(str, str2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp onActivityStopped", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        z0 z0Var = new z0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(z0Var, 10000L, false);
    }
}

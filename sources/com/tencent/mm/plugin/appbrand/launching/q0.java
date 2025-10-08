package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
public abstract class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandLaunchReferrer f80165d;

    /* renamed from: e, reason: collision with root package name */
    public final p0 f80166e;

    /* renamed from: f, reason: collision with root package name */
    public final int f80167f;

    /* renamed from: g, reason: collision with root package name */
    public final int f80168g;

    /* renamed from: h, reason: collision with root package name */
    public volatile String f80169h;

    /* renamed from: i, reason: collision with root package name */
    public volatile String f80170i;

    /* renamed from: m, reason: collision with root package name */
    public final String f80171m;

    /* renamed from: n, reason: collision with root package name */
    public AppBrandStatObject f80172n;

    /* renamed from: o, reason: collision with root package name */
    public final ActivityStarterIpcDelegate f80173o;

    public q0(LaunchParcel launchParcel, p0 p0Var) {
        this.f80166e = p0Var;
        this.f80167f = launchParcel.f80018g;
        this.f80169h = launchParcel.f80016e;
        this.f80170i = launchParcel.f80015d;
        this.f80168g = launchParcel.f80017f;
        this.f80172n = launchParcel.f80024o;
        this.f80171m = launchParcel.f80020i;
        this.f80173o = launchParcel.f80038x;
        this.f80165d = launchParcel.f80025p;
    }
}

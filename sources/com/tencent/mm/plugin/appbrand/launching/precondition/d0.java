package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.sdk.platformtools.m2;
import j11.v0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes8.dex */
public final class d0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final int f80078d;

    /* renamed from: e, reason: collision with root package name */
    public final LaunchParcel f80079e;

    /* renamed from: f, reason: collision with root package name */
    public final String f80080f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.p f80081g;

    /* renamed from: h, reason: collision with root package name */
    public final v0 f80082h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f80083i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.luggage.sdk.launching.p f80084m;

    public d0(int i16, LaunchParcel parcel, String instanceId, di5.p pVar, v0 v0Var, boolean z16, com.tencent.luggage.sdk.launching.p wxaColdStartMode) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        kotlin.jvm.internal.o.g(wxaColdStartMode, "wxaColdStartMode");
        this.f80078d = i16;
        this.f80079e = parcel;
        this.f80080f = instanceId;
        this.f80081g = pVar;
        this.f80082h = v0Var;
        this.f80083i = z16;
        this.f80084m = wxaColdStartMode;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "AppBrandPreRenderColdStartService.Loader-" + this.f80078d;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("run()-start, id:");
        sb6.append(this.f80078d);
        sb6.append(", username:");
        LaunchParcel launchParcel = this.f80079e;
        sb6.append(launchParcel.f80015d);
        sb6.append(", appId:");
        sb6.append(launchParcel.f80016e);
        sb6.append(", versionType:");
        sb6.append(launchParcel.f80018g);
        sb6.append(", instanceId:");
        sb6.append(this.f80080f);
        sb6.append(", path:");
        sb6.append(launchParcel.f80020i);
        m2.j("MicroMsg.AppBrandPreRenderColdStartService.Loader", sb6.toString(), null);
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new c0(this, null), 2, null);
    }
}

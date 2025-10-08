package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final LaunchParcel f80401d;

    /* renamed from: e, reason: collision with root package name */
    public final String f80402e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f80403f;

    /* renamed from: g, reason: collision with root package name */
    public final a1 f80404g;

    /* renamed from: h, reason: collision with root package name */
    public final b1 f80405h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f80406i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.luggage.sdk.launching.p f80407m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w0(LaunchParcel launchParcel, String instanceId, boolean z16, a1 a1Var) {
        this(launchParcel, instanceId, z16, a1Var, null, 16, null);
        kotlin.jvm.internal.o.g(launchParcel, "launchParcel");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
    }

    public static final Object a(w0 w0Var, LaunchParcel launchParcel, a1 a1Var, Continuation continuation) {
        w0Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        x0 x0Var = new x0(launchParcel, w0Var.f80402e, w0Var.f80403f, new v0(rVar, a1Var), w0Var.f80405h);
        x0Var.A = w0Var.f80407m;
        launchParcel.P = x0Var.A;
        x0Var.run();
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f80406i) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new u0(this, null), 2, null);
        } else {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new t0(this, null), 2, null);
        }
    }

    public w0(LaunchParcel launchParcel, String instanceId, boolean z16, a1 a1Var, b1 b1Var) {
        kotlin.jvm.internal.o.g(launchParcel, "launchParcel");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        this.f80401d = launchParcel;
        this.f80402e = instanceId;
        this.f80403f = z16;
        this.f80404g = a1Var;
        this.f80405h = b1Var;
        boolean z17 = false;
        if (!z16) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_launch_migrate_during_get_contact, com.tencent.mm.sdk.platformtools.z.f182623h <= 671096831 ? 1 : 0) == 1) {
                z17 = true;
            }
        }
        this.f80406i = z17;
        this.f80407m = com.tencent.luggage.sdk.launching.p.LEGACY;
    }

    public /* synthetic */ w0(LaunchParcel launchParcel, String str, boolean z16, a1 a1Var, b1 b1Var, int i16, kotlin.jvm.internal.i iVar) {
        this(launchParcel, str, (i16 & 4) != 0 ? false : z16, (i16 & 8) != 0 ? null : a1Var, (i16 & 16) != 0 ? null : b1Var);
    }
}

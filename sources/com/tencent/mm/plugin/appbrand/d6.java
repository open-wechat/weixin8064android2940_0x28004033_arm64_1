package com.tencent.mm.plugin.appbrand;

import android.os.Looper;
import android.os.SystemClock;

/* loaded from: classes8.dex */
public final class d6 {
    public d6(kotlin.jvm.internal.i iVar) {
    }

    public final void a(boolean z16) {
        if (!com.tencent.mm.sdk.platformtools.a3.q()) {
            ah0.v.V(new z5(z16));
            return;
        }
        long j16 = AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70531i;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 < AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70530h) {
            return;
        }
        AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent.f70531i = SystemClock.elapsedRealtime();
        final c6 c6Var = new c6(z16);
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            c6Var.invoke();
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).b(new Runnable(c6Var) { // from class: com.tencent.mm.plugin.appbrand.e6

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f73560d;

            {
                kotlin.jvm.internal.o.g(c6Var, "function");
                this.f73560d = c6Var;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f73560d.invoke();
            }
        }, "AppBrandRuntimeSuspendingMMGuardCheckSuspendedEvent");
    }
}

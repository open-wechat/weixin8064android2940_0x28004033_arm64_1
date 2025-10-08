package com.tencent.mm.feature.performance;

/* loaded from: classes11.dex */
public final class n4 implements nh.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final lf3.g f63673a;

    public n4(r4 r4Var) {
        this.f63673a = r4Var.Fa("Compositors", new m4(this));
    }

    public final boolean a(yg.c1 monitors) {
        kotlin.jvm.internal.o.g(monitors, "monitors");
        if (ph5.c0.i("canary", "module", "dataSampling", "alertThermal", "alertBatt").contains(monitors.f436327s)) {
            return true;
        }
        return (monitors instanceof nh.w0) && ph5.c0.i("ExplicitBg", "ExplicitBgPoll", "ExcessiveCpu", "CpuAlert", "CpuAlertDeepBg", "UserAbsent").contains(((nh.w0) monitors).z());
    }
}

package com.tencent.mm.plugin.performance.watchdogs;

import android.os.Process;
import c70.s3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes11.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f144320a = new s0();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f144321b = r4.H("oom_monitor");

    /* renamed from: c, reason: collision with root package name */
    public static final String f144322c = t0.a() + "_pid";

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f144323d = oh5.h.a(r0.f144314d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f144324e = oh5.h.a(q0.f144311d);

    public final void a(s3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (!((Boolean) ((oh5.n) f144323d).getValue()).booleanValue()) {
            m2.e("MicroMsg.NativeOOMMonitor", "disabled", null);
            return;
        }
        m0.f144296c.h(info);
        p0.f144305c.h(info);
        n0 n0Var = n0.f144298a;
        long j16 = info.f19893n;
        if (2147483649L <= j16 && j16 < 500000000001L) {
            String str = n0.f144299b;
            r4 r4Var = f144321b;
            long jP = r4Var.p(str, -1L);
            long j17 = info.f19893n;
            if (j17 > jP) {
                r4Var.y(str, j17);
                r4Var.y(n0.f144300c, System.currentTimeMillis());
            }
        }
    }

    public final void b() {
        try {
            m0.f144296c.e();
            p0.f144305c.e();
            n0.f144298a.a();
            f144321b.x(f144322c, Process.myPid());
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.NativeOOMMonitor", th6, "", new Object[0]);
        }
    }
}

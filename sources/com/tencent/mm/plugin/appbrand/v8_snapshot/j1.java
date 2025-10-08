package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.app.a4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class j1 {

    /* renamed from: a */
    public static final j1 f85489a = new j1();

    /* renamed from: b */
    public static final AtomicBoolean f85490b = new AtomicBoolean(false);

    /* renamed from: c */
    public static final String[] f85491c = {z9.f182649a, z9.f182654f, z9.f182655g, z9.f182656h, z9.f182657i, z9.f182658j};

    /* renamed from: d */
    public static final String f85492d;

    /* renamed from: e */
    public static final String f85493e;

    /* renamed from: f */
    public static final String f85494f;

    static {
        String str = com.tencent.mm.app.z.f51272c;
        f85492d = "V8ConsecutiveCrash#StartTimeMills_" + str;
        f85493e = "V8ConsecutiveCrash#NotCrash_" + str;
        f85494f = "V8ConsecutiveCrash#Count_" + str;
    }

    public final void a(long j16) {
        r4 r4VarA;
        if (f85490b.compareAndSet(false, true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.V8CrashMonitor", "enable", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
            r4 r4VarA2 = k0Var.a();
            String str = f85492d;
            long j17 = r4VarA2 != null ? r4VarA2.getLong(str, 0L) : 0L;
            if (jCurrentTimeMillis - j17 > j16) {
                b(0);
            }
            r4 r4VarA3 = k0Var.a();
            String str2 = f85493e;
            if (r4VarA3 != null ? r4VarA3.getBoolean(str2, true) : true) {
                b(0);
            }
            r4 r4VarA4 = k0Var.a();
            if (((r4VarA4 != null ? r4VarA4.getInt(f85494f, 0) : 0) == 0 || 0 == j17) && (r4VarA = k0Var.a()) != null) {
                r4VarA.y(str, jCurrentTimeMillis);
            }
            r4 r4VarA5 = k0Var.a();
            if (r4VarA5 != null) {
                r4VarA5.C(str2, true);
            }
            a4.a(new i1());
        }
    }

    public final void b(int i16) {
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.x(f85494f, i16);
        }
    }
}

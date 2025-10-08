package nt0;

import android.os.SystemClock;

/* loaded from: classes7.dex */
public abstract class kc {

    /* renamed from: a */
    public static volatile boolean f314306a;

    /* renamed from: b */
    public static long f314307b;

    /* renamed from: c */
    public static long f314308c;

    /* renamed from: d */
    public static final Object f314309d;

    static {
        fp.d.f232516a = new jc();
        f314307b = -1L;
        f314308c = -1L;
        f314309d = new Object();
    }

    public static long a() {
        if (com.tencent.mm.sdk.platformtools.a3.q() && rg0.j1.h() && rg0.j1.i().f345523k) {
            rg0.j1.i();
            if (rg0.j1.b().m()) {
                try {
                    return c();
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeHelper", th6.getMessage(), null);
                    return 0L;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeHelper", "account error", null);
        return 0L;
    }

    public static long b() {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = com.tencent.mm.sdk.platformtools.r4.H("time").getLong("client_server_elapsed_time_long", jElapsedRealtime);
            long j17 = com.tencent.mm.sdk.platformtools.r4.H("time").getLong("client_server_time_long", 0L);
            return 0 < j17 ? j17 + Math.max(0L, jElapsedRealtime - j16) : System.currentTimeMillis();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimeHelper", "getCurrentServerTimeNoMMProcess %s", th6.getMessage());
            return System.currentTimeMillis();
        }
    }

    public static long c() {
        long jMax;
        if (!f314306a) {
            return System.currentTimeMillis();
        }
        synchronized (f314309d) {
            jMax = f314307b + Math.max(0L, SystemClock.elapsedRealtime() - f314308c);
        }
        return jMax;
    }

    public static long d() {
        return c();
    }

    public static int e() {
        return (int) (c() / 1000);
    }

    public static long f(long j16) {
        return (c() / 1000) - j16;
    }

    public static void g(long j16) {
        synchronized (f314309d) {
            if (f314306a) {
                f314307b = Math.max(j16, c());
            } else {
                f314307b = j16;
            }
            f314308c = SystemClock.elapsedRealtime();
            f314306a = true;
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("time");
        r4VarH.getClass();
        r4VarH.putLong("client_server_time_long", f314307b);
        com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("time");
        r4VarH2.getClass();
        r4VarH2.putLong("client_server_elapsed_time_long", f314308c);
    }
}

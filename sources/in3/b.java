package in3;

import android.content.SharedPreferences;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import nt0.w1;
import oh5.l;
import ph5.c1;
import rg0.j1;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static r4 f271232c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f271233d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f271234e;

    /* renamed from: g, reason: collision with root package name */
    public static long f271236g;

    /* renamed from: a, reason: collision with root package name */
    public static final b f271230a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f271231b = c1.h(new l(3600000L, 3), new l(86400000L, 10));

    /* renamed from: f, reason: collision with root package name */
    public static final long f271235f = 86400000;

    static {
        f271236g = 604800L;
        try {
            boolean zA = j1.a();
            if (zA && f271232c == null) {
                f271232c = r4.H(w1.s() + "_scan_crash_mmkv");
            }
            m2.j("MicroMsg.ScanCrashManager", "initMMKV %s, mmkv: %s", Boolean.valueOf(zA), f271232c);
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCrashManager", e16, "checkInitMMKV exception", new Object[0]);
        }
        f271230a.getClass();
        long jBa = ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_scan_merge_disable_scan_goods_duration_seconds, 604800L);
        String str = z.f182616a;
        f271236g = 86400 <= jBa && jBa < 604801 ? jBa : 604800L;
        m2.j("MicroMsg.ScanCrashManager", "initCrashConfig crashValidDuration: " + f271236g, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b4, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanCrashManager", "checkWillCrash time: " + r10 + ", crashLimit: " + r9 + ", currentCrashCount: " + r15 + ", newCrashList: " + r12.size() + ", willCrash: " + r8, null);
        r13.clear();
        r13.addAll(r12);
        r24.f399104e = r8;
        r4 = r4;
        r24.f399105f = r4;
        r24.f399106g = r6;
        r1 = r25;
        r2 = r18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(wq4.fi5 r24, di5.q r25) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: in3.b.b(wq4.fi5, di5.q):void");
    }

    public final void a() {
        r4 r4Var = f271232c;
        long j16 = r4Var != null ? r4Var.getLong("key_crash_valid_timestamp", 0L) : 0L;
        m2.j("MicroMsg.ScanCrashManager", "checkCrashExpired crashValidTime: %s", Long.valueOf(j16));
        if (j16 > 0 && b4.b(j16, f271236g * 1000)) {
            m2.j("MicroMsg.ScanCrashManager", "checkCrashExpired crashInfo expire and clear", null);
            r4 r4Var2 = f271232c;
            if (r4Var2 != null) {
                r4Var2.d();
            }
            c(false, 0L);
            f271233d = false;
        }
    }

    public final void c(boolean z16, long j16) {
        SharedPreferences.Editor editorPutLong;
        SharedPreferences.Editor editorPutLong2;
        m2.j("MicroMsg.ScanCrashManager", "saveWillCrash willCrash: " + z16 + ", timeLimit: " + j16, null);
        f271233d = z16;
        r4 r4Var = f271232c;
        if (r4Var == null || (editorPutLong = ((r4) r4Var.putBoolean("key_will_crash", z16)).putLong("key_will_crash_time_limit", j16)) == null || (editorPutLong2 = editorPutLong.putLong("key_crash_valid_timestamp", System.currentTimeMillis())) == null) {
            return;
        }
        editorPutLong2.apply();
    }
}

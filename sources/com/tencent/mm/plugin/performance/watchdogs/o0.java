package com.tencent.mm.plugin.performance.watchdogs;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class o0 {

    /* renamed from: a */
    public int f144302a;

    public final String a() {
        return t0.a() + '_' + c() + '_' + this.f144302a;
    }

    public final String b(int i16) {
        return t0.a() + '_' + c() + '_' + i16;
    }

    public abstract String c();

    public abstract int d();

    public final void e() {
        boolean z16;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i16 < 20) {
            String strB = b(i16);
            r4 r4Var = s0.f144321b;
            int i18 = i16;
            long jP = r4Var.p(strB, -1L);
            long jMax = j18;
            if (jP > j16) {
                jMax = Math.max(jP, jMax);
                j17 += jP;
                i17++;
            }
            m2.j("MicroMsg.NativeOOMMonitor", c() + " report [" + strB + ", " + r4Var.p(strB, -1L) + ']', null);
            i16 = i18 + 1;
            j18 = jMax;
            j16 = 0;
        }
        long j19 = j18;
        if (i17 == 0) {
            m2.j("MicroMsg.NativeOOMMonitor", c() + " no data to report", null);
            return;
        }
        s0 s0Var = s0.f144320a;
        int iN = s0.f144321b.n(s0.f144322c, -1);
        if (Build.VERSION.SDK_INT < 30) {
            z16 = true;
            break;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) ((oh5.n) s0.f144324e).getValue()).getHistoricalProcessExitReasons(null, iN, 16);
        kotlin.jvm.internal.o.f(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        historicalProcessExitReasons.toString();
        if (!historicalProcessExitReasons.isEmpty()) {
            for (ApplicationExitInfo applicationExitInfo : historicalProcessExitReasons) {
                if (applicationExitInfo.getPid() == iN && (applicationExitInfo.getReason() == 10 || applicationExitInfo.getReason() == 11)) {
                    z16 = true;
                    break;
                }
            }
        }
        z16 = false;
        if (z16) {
            m2.j("MicroMsg.NativeOOMMonitor", "user requested last exit", null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alive-check", i17);
        jSONObject.put("avg-native", j17 / i17);
        yh.k0.f436737a.a(new yh.j0(d(), null, 0, 0, 0L, j19, 0L, 0, null, 0, null, 0, null, 0L, 0L, 0L, null, null, 0, 0, 0, 0, 0, 0L, null, null, yh.l0.b(jSONObject), 0, 0, null, null, 0, 0, -67108898, 1, null));
        f();
    }

    public final void f() {
        m2.j("MicroMsg.NativeOOMMonitor", c() + " reset", null);
        for (int i16 = 19; -1 < i16; i16--) {
            String strB = b(i16);
            r4 r4Var = s0.f144321b;
            r4Var.R(strB);
            c();
            r4Var.p(strB, -1L);
        }
        s0.f144321b.f182468d.sync();
        this.f144302a = 0;
    }

    public final void g(long j16) {
        if (this.f144302a < 20) {
            s0.f144321b.y(a(), j16);
            m2.j("MicroMsg.NativeOOMMonitor", c() + " store [" + a() + ", " + j16 + ']', null);
            this.f144302a = this.f144302a + 1;
        }
        s0.f144321b.f182468d.sync();
    }
}

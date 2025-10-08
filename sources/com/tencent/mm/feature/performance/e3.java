package com.tencent.mm.feature.performance;

import android.os.Handler;
import android.os.Process;

/* loaded from: classes11.dex */
public final class e3 implements Runnable {

    /* renamed from: d */
    public int f63614d;

    /* renamed from: e */
    public long f63615e;

    /* renamed from: f */
    public long f63616f;

    @Override // java.lang.Runnable
    public void run() {
        dh.t1 t1VarD = dh.u1.d(Process.myPid());
        if (t1VarD != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA = t1VarD.a();
            long j16 = this.f63615e;
            boolean z16 = false;
            if (1 <= j16 && j16 < jCurrentTimeMillis) {
                long j17 = this.f63616f;
                if (1 <= j17 && j17 < jA) {
                    z16 = true;
                }
                if (z16) {
                    f3 f3Var = f3.f63625a;
                    kotlin.jvm.internal.o.o("appContext");
                    throw null;
                }
            }
            f3 f3Var2 = f3.f63625a;
            String text = "update cpuTime " + this.f63614d + " skip: last=" + this.f63616f + ", curr=" + jA;
            kotlin.jvm.internal.o.g(text, "text");
            if (com.tencent.mm.sdk.platformtools.m2.f182329b != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcCpuFeatureService", text, null);
            }
            this.f63615e = jCurrentTimeMillis;
            this.f63616f = jA;
        }
        this.f63614d++;
        f3 f3Var3 = f3.f63625a;
        if (f3.f63626b) {
            nl.k kVar = nl.k.P;
            if (kVar.k(String.valueOf(-1L)) * 1000 > 0) {
                ((Handler) ((oh5.n) f3.f63627c).getValue()).postDelayed(this, kVar.k(String.valueOf(-1L)) * 1000);
            }
        }
    }
}

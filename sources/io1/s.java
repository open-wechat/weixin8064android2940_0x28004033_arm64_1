package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ho1.k0 f271666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long[] f271667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271668f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f271669g;

    public s(ho1.k0 k0Var, long[] jArr, CancellationSignal cancellationSignal, o oVar) {
        this.f271666d = k0Var;
        this.f271667e = jArr;
        this.f271668f = cancellationSignal;
        this.f271669g = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j16;
        boolean z16;
        boolean z17;
        long j17;
        long j18;
        long j19;
        ho1.k0 k0Var = this.f271666d;
        long j26 = -1;
        if (k0Var.f263688o != null) {
            synchronized (k0Var) {
                if (k0Var.f263683j < 0) {
                    k0Var.f263683j = 0L;
                }
                if (k0Var.f263684k < 0) {
                    k0Var.f263684k = 0L;
                }
                j18 = k0Var.f263683j;
                j19 = k0Var.f263684k;
            }
            m2.j("MicroMsg.CleanCalcLogic", "OriginalMedia phase cached, sent: " + j18 + ", received: " + j19, null);
            long[] jArr = this.f271667e;
            synchronized (jArr) {
                long j27 = jArr[0] | 4;
                jArr[0] = j27;
                j17 = j18 + j19;
                jArr[3] = j17;
                if ((j27 & 5) == 5) {
                    j26 = jArr[2];
                } else {
                    j17 = -1;
                }
                z17 = j27 == 7;
            }
        } else {
            n nVarB = v.b(this.f271668f);
            m2.j("MicroMsg.CleanCalcLogic", "OriginalMedia phase loaded, sent: " + nVarB.f271607a + ", received: " + nVarB.f271608b, null);
            long[] jArr2 = this.f271667e;
            synchronized (jArr2) {
                long j28 = jArr2[0] | 4;
                jArr2[0] = j28;
                j16 = nVarB.f271607a + nVarB.f271608b;
                jArr2[3] = j16;
                if ((j28 & 5) == 5) {
                    j26 = jArr2[2];
                } else {
                    j16 = -1;
                }
                z16 = j28 == 7;
            }
            ho1.k0 k0Var2 = this.f271666d;
            synchronized (k0Var2) {
                k0Var2.f263683j = nVarB.f271607a;
                k0Var2.f263684k = nVarB.f271608b;
                k0Var2.f263688o = nVarB.f271609c;
            }
            z17 = z16;
            j17 = j16;
        }
        long j29 = j26;
        CancellationSignal cancellationSignal = this.f271668f;
        if ((cancellationSignal != null && cancellationSignal.isCanceled()) || j29 < 0) {
            return;
        }
        this.f271669g.a(3, j17);
        this.f271669g.a(2, j29);
        if (z17) {
            this.f271669g.a(6, 0L);
        }
    }
}

package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.b2;
import com.tencent.mm.vfs.y1;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

/* loaded from: classes10.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ho1.k0 f271659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long[] f271660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f271661g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f271662h;

    public r(CancellationSignal cancellationSignal, ho1.k0 k0Var, long[] jArr, boolean z16, o oVar) {
        this.f271658d = cancellationSignal;
        this.f271659e = k0Var;
        this.f271660f = jArr;
        this.f271661g = z16;
        this.f271662h = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException, IOException {
        y1 y1VarC;
        long j16;
        long j17;
        long j18;
        boolean z16;
        long j19;
        long j26;
        long j27;
        boolean z17 = false;
        ho1.l0.f(0, this.f271658d);
        ho1.k0 k0Var = this.f271659e;
        if (k0Var.f263676c > 0) {
            y1VarC = new y1();
            synchronized (k0Var) {
                if (k0Var.f263677d < 0) {
                    k0Var.f263677d = 0L;
                }
                if (k0Var.f263679f < 0) {
                    k0Var.f263679f = 0L;
                }
                if (k0Var.f263681h < 0) {
                    k0Var.f263681h = 0L;
                }
                y1VarC.f199932a = k0Var.f263676c;
                y1VarC.f199933b = k0Var.f263677d;
                y1VarC.f199934c = k0Var.f263679f;
                y1VarC.f199937f = k0Var.f263681h;
                ph5.v.n(k0Var.f263686m, y1VarC.f199939h, 0, 0, 0, 14, null);
            }
            StringBuilder sb6 = new StringBuilder("FastList phase cached, total: ");
            sb6.append(y1VarC.f199932a);
            sb6.append(", cache: ");
            sb6.append(y1VarC.f199933b);
            sb6.append(", otherAcc: ");
            sb6.append(y1VarC.f199934c);
            sb6.append(", module: ");
            sb6.append(y1VarC.f199937f);
            sb6.append(", spSize: ");
            String string = Arrays.toString(y1VarC.f199939h);
            kotlin.jvm.internal.o.f(string, "toString(...)");
            sb6.append(string);
            m2.j("MicroMsg.CleanCalcLogic", sb6.toString(), null);
            long[] jArr = this.f271660f;
            ho1.k0 k0Var2 = this.f271659e;
            synchronized (jArr) {
                long j28 = jArr[0] | 1;
                jArr[0] = j28;
                long j29 = jArr[1];
                long[] jArr2 = y1VarC.f199939h;
                long j36 = j29 + jArr2[1];
                jArr[1] = j36;
                long j37 = j36 + jArr2[2];
                jArr[1] = j37;
                j26 = k0Var2.f263677d;
                jArr[2] = j26;
                if ((j28 & 5) == 5) {
                    j18 = jArr[3];
                } else {
                    j26 = -1;
                    j18 = -1;
                }
                j27 = (j28 & 3) == 3 ? j37 : -1L;
                z16 = j28 == 7;
            }
            j16 = j27;
        } else {
            h43.f0.c(true);
            b0.f271490i.b();
            b2.g(System.currentTimeMillis());
            y1VarC = b2.c(ph5.p0.f327427d, this.f271658d, this.f271661g);
            StringBuilder sb7 = new StringBuilder("FastList phase loaded, total: ");
            sb7.append(y1VarC.f199932a);
            sb7.append(", cache: ");
            sb7.append(y1VarC.f199933b);
            sb7.append(", otherAcc: ");
            sb7.append(y1VarC.f199934c);
            sb7.append(", module: ");
            sb7.append(y1VarC.f199937f);
            sb7.append(", spSize: ");
            String string2 = Arrays.toString(y1VarC.f199939h);
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            sb7.append(string2);
            m2.j("MicroMsg.CleanCalcLogic", sb7.toString(), null);
            long[] jArr3 = this.f271660f;
            synchronized (jArr3) {
                long j38 = jArr3[0] | 1;
                jArr3[0] = j38;
                long j39 = jArr3[1];
                long[] jArr4 = y1VarC.f199939h;
                long j46 = j39 + jArr4[1];
                jArr3[1] = j46;
                j16 = j46 + jArr4[2];
                jArr3[1] = j16;
                j17 = y1VarC.f199933b;
                jArr3[2] = j17;
                if ((j38 & 5) == 5) {
                    j18 = jArr3[3];
                } else {
                    j17 = -1;
                    j18 = -1;
                }
                if ((j38 & 3) != 3) {
                    j16 = -1;
                }
                z16 = j38 == 7;
            }
            ho1.k0 k0Var3 = this.f271659e;
            synchronized (k0Var3) {
                j19 = j17;
                k0Var3.f263676c = y1VarC.f199932a;
                k0Var3.f263677d = y1VarC.f199933b;
                if (j16 >= 0) {
                    k0Var3.f263678e = j16;
                }
                k0Var3.f263679f = y1VarC.f199934c;
                k0Var3.f263680g = y1VarC.f199935d;
                k0Var3.f263681h = y1VarC.f199937f;
                k0Var3.f263682i = y1VarC.f199938g;
                ph5.v.n(y1VarC.f199936e, k0Var3.f263685l, 0, 0, 0, 14, null);
                ph5.v.n(y1VarC.f199939h, k0Var3.f263686m, 0, 0, 0, 14, null);
                ph5.v.m(y1VarC.f199940i, k0Var3.f263687n, 0, 0, 0, 14, null);
            }
            j26 = j19;
        }
        CancellationSignal cancellationSignal = this.f271658d;
        if (cancellationSignal != null && cancellationSignal.isCanceled()) {
            z17 = true;
        }
        if (z17) {
            this.f271662h.onCancelled();
            return;
        }
        this.f271662h.a(1, y1VarC.f199932a);
        if (j26 >= 0) {
            this.f271662h.a(3, j18);
            this.f271662h.a(2, j26);
        }
        if (j16 >= 0) {
            this.f271662h.a(4, j16);
        }
        long j47 = y1VarC.f199934c;
        if (ho1.l0.e(y1VarC.f199937f, this.f271659e.f263674a)) {
            j47 += y1VarC.f199937f;
        }
        this.f271662h.a(5, j47);
        if (z16) {
            this.f271662h.a(6, 0L);
        }
    }
}

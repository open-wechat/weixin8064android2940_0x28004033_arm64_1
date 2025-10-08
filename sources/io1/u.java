package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ho1.k0 f271684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long[] f271685f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f271686g;

    public u(CancellationSignal cancellationSignal, ho1.k0 k0Var, long[] jArr, o oVar) {
        this.f271683d = cancellationSignal;
        this.f271684e = k0Var;
        this.f271685f = jArr;
        this.f271686g = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        long jLongForQuery;
        boolean z16;
        vl1.x xVar = vl1.x.f384279a;
        xVar.w(true, this.f271683d);
        CancellationSignal cancellationSignal = this.f271683d;
        t tVar = new t(cancellationSignal, this.f271686g);
        xVar.r(tVar, cancellationSignal);
        if (tVar.f271676a) {
            return;
        }
        ho1.l0.f(0, this.f271683d);
        m2.j("MicroMsg.CleanCalcLogic", "Done index upgrade and scan.", null);
        ((rd5.t0) rd5.t0.f344539d).a(new s(this.f271684e, this.f271685f, this.f271683d, this.f271686g));
        long j16 = this.f271684e.f263678e;
        if (j16 > 0) {
            m2.j("MicroMsg.CleanCalcLogic", "IndexDB phase cached, account: " + j16, null);
            long[] jArr = this.f271685f;
            synchronized (jArr) {
                long j17 = jArr[0] | 2;
                jArr[0] = j17;
                jArr[1] = j16;
                z16 = j17 == 7;
            }
        } else {
            CancellationSignal cancellationSignal2 = this.f271683d;
            xl1.i iVarL = xVar.l();
            iVarL.getClass();
            try {
                jLongForQuery = DatabaseUtils.longForQuery(iVarL.f424677d.r(), "SELECT sum(diskSpace) FROM (SELECT DISTINCT diskSpace, path FROM WxFileIndex3)", null);
            } catch (RuntimeException e16) {
                m2.n("MicroMsg.WxFileIndexStorage", e16, "Cannot get media summery.", new Object[0]);
                jLongForQuery = 0;
            }
            long j18 = jLongForQuery + v.a(cancellationSignal2)[1];
            m2.j("MicroMsg.CleanCalcLogic", "IndexDB phase loaded, account: " + j18, null);
            long[] jArr2 = this.f271685f;
            synchronized (jArr2) {
                long j19 = jArr2[0] | 2;
                jArr2[0] = j19;
                long j26 = jArr2[1] + j18;
                jArr2[1] = j26;
                j16 = (j19 & 3) == 3 ? j26 : -1L;
                z16 = j19 == 7;
            }
            if (j16 >= 0) {
                ho1.k0 k0Var = this.f271684e;
                synchronized (k0Var) {
                    k0Var.f263678e = j16;
                }
            }
        }
        if (j16 >= 0) {
            CancellationSignal cancellationSignal3 = this.f271683d;
            if (cancellationSignal3 != null && cancellationSignal3.isCanceled()) {
                this.f271686g.onCancelled();
                return;
            }
            this.f271686g.a(4, j16);
            if (z16) {
                this.f271686g.a(6, 0L);
            }
        }
    }
}

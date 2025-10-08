package un5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class q implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final long f374487d;

    /* renamed from: e, reason: collision with root package name */
    public final long f374488e;

    /* renamed from: f, reason: collision with root package name */
    public final TimeUnit f374489f;

    /* renamed from: g, reason: collision with root package name */
    public final rn5.q f374490g;

    public q(long j16, long j17, TimeUnit timeUnit, rn5.q qVar) {
        this.f374487d = j16;
        this.f374488e = j17;
        this.f374489f = timeUnit;
        this.f374490g = qVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        rn5.p pVarCreateWorker = this.f374490g.createWorker();
        rVar.e(pVarCreateWorker);
        p pVar = new p(this, rVar, pVarCreateWorker);
        pVarCreateWorker.getClass();
        long j16 = this.f374488e;
        TimeUnit timeUnit = this.f374489f;
        long nanos = timeUnit.toNanos(j16);
        long nanos2 = TimeUnit.MILLISECONDS.toNanos(pVarCreateWorker.a());
        long j17 = this.f374487d;
        long nanos3 = nanos2 + timeUnit.toNanos(j17);
        co5.e eVar = new co5.e();
        rn5.o oVar = new rn5.o(pVarCreateWorker, nanos2, nanos3, pVar, eVar, nanos);
        co5.e eVar2 = new co5.e();
        eVar.a(eVar2);
        eVar2.a(pVarCreateWorker.e(oVar, j17, timeUnit));
    }
}

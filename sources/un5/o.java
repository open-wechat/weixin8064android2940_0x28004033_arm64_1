package un5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class o implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final long f374481d;

    /* renamed from: e, reason: collision with root package name */
    public final TimeUnit f374482e;

    /* renamed from: f, reason: collision with root package name */
    public final rn5.q f374483f;

    public o(long j16, TimeUnit timeUnit, rn5.q qVar) {
        this.f374481d = j16;
        this.f374482e = timeUnit;
        this.f374483f = qVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        rn5.p pVarCreateWorker = this.f374483f.createWorker();
        rVar.e(pVarCreateWorker);
        pVarCreateWorker.e(new n(this, rVar), this.f374481d, this.f374482e);
    }
}

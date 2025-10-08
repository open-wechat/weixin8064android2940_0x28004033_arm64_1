package un5;

/* loaded from: classes14.dex */
public final class d0 implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final rn5.q f374454d;

    /* renamed from: e, reason: collision with root package name */
    public final rn5.l f374455e;

    public d0(rn5.l lVar, rn5.q qVar) {
        this.f374454d = qVar;
        this.f374455e = lVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        rn5.p pVarCreateWorker = this.f374454d.createWorker();
        rVar.e(pVarCreateWorker);
        pVarCreateWorker.d(new c0(this, rVar, pVarCreateWorker));
    }
}

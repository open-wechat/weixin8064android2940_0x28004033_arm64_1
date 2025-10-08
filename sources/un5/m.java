package un5;

/* loaded from: classes14.dex */
public final class m implements rn5.i {

    /* renamed from: d, reason: collision with root package name */
    public final rn5.l f374478d;

    /* renamed from: e, reason: collision with root package name */
    public final tn5.e f374479e;

    public m(rn5.l lVar, tn5.e eVar) {
        this.f374478d = lVar;
        this.f374479e = eVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        l lVar = new l(rVar, this.f374479e);
        rVar.e(lVar);
        this.f374478d.i(lVar);
    }
}

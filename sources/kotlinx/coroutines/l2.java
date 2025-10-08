package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class l2 extends n {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f293199d;

    public l2(di5.l lVar) {
        this.f293199d = lVar;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        this.f293199d.invoke(th6);
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return oh5.f0.f319900a;
    }

    public String toString() {
        return "InvokeOnCancel[" + this.f293199d.getClass().getSimpleName() + '@' + b1.a(this) + ']';
    }
}

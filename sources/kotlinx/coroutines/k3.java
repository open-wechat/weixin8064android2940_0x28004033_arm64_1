package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class k3 extends i {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.internal.t f293197d;

    public k3(kotlinx.coroutines.internal.t tVar) {
        this.f293197d = tVar;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        this.f293197d.q();
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return oh5.f0.f319900a;
    }

    public String toString() {
        return "RemoveOnCancel[" + this.f293197d + ']';
    }
}

package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class s1 extends n {

    /* renamed from: d, reason: collision with root package name */
    public final r1 f293227d;

    public s1(r1 r1Var) {
        this.f293227d = r1Var;
    }

    @Override // kotlinx.coroutines.o
    public void a(Throwable th6) {
        this.f293227d.dispose();
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return oh5.f0.f319900a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f293227d + ']';
    }
}

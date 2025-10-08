package vi2;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382334d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(p2 p2Var) {
        super(0);
        this.f382334d = p2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b32.j1 j1Var = this.f382334d.f382335d;
        if (j1Var == null) {
            kotlin.jvm.internal.o.o("locationWidget");
            throw null;
        }
        um2.b bVar = (um2.b) j1Var;
        if (!bVar.f374335n) {
            bVar.f374334m = true;
            bVar.a().c();
        }
        return oh5.f0.f319900a;
    }
}

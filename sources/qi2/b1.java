package qi2;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f337292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(i1 i1Var) {
        super(0);
        this.f337292d = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        i1 i1Var = this.f337292d;
        l1 l1Var = i1Var.f337338c;
        if (l1Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l1Var.f();
        i1Var.c();
        return oh5.f0.f319900a;
    }
}

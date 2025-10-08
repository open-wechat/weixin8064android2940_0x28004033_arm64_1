package l32;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f295533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i0 i0Var) {
        super(0);
        this.f295533d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i0 i0Var = this.f295533d;
        l0 l0Var = i0Var.f295556c;
        if (l0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        l0Var.f();
        i0Var.c();
        return oh5.f0.f319900a;
    }
}

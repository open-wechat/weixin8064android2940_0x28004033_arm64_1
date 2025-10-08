package ni5;

/* loaded from: classes11.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f311674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var) {
        super(0);
        this.f311674d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f311674d;
        kk5.o0 returnType = k0Var.l().getReturnType();
        kotlin.jvm.internal.o.d(returnType);
        return new w3(returnType, new g0(k0Var));
    }
}

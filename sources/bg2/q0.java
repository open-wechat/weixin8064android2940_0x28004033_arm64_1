package bg2;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f15595e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(boolean z16, v0 v0Var) {
        super(0);
        this.f15594d = z16;
        this.f15595e = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f15594d;
        v0 v0Var = this.f15595e;
        if (z16) {
            v0Var.k0();
        } else {
            v0Var.J();
        }
        return oh5.f0.f319900a;
    }
}

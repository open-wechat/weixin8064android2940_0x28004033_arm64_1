package am1;

/* loaded from: classes8.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f4391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(p1 p1Var, boolean z16) {
        super(0);
        this.f4391d = p1Var;
        this.f4392e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        b1 b1Var = this.f4391d.f4411b;
        if (b1Var != null) {
            b1Var.a(this.f4392e ? a1.f4323e : a1.f4322d);
        }
        return oh5.f0.f319900a;
    }
}

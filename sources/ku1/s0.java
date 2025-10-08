package ku1;

/* loaded from: classes10.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f294125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f294126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f294127f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var, int i16, String str) {
        super(0);
        this.f294125d = u0Var;
        this.f294126e = i16;
        this.f294127f = str;
    }

    @Override // di5.a
    public Object invoke() {
        mu1.b0 b0Var = this.f294125d.f294136e;
        if (b0Var != null) {
            b0Var.f306981d.b(this.f294126e, this.f294127f);
        }
        return oh5.f0.f319900a;
    }
}

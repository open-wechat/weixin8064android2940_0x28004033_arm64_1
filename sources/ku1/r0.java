package ku1;

/* loaded from: classes10.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f294121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f294122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f294123f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(u0 u0Var, String str, int i16) {
        super(0);
        this.f294121d = u0Var;
        this.f294122e = str;
        this.f294123f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        mu1.b0 b0Var = this.f294121d.f294136e;
        if (b0Var != null) {
            b0Var.f306981d.f(this.f294123f, this.f294122e);
        }
        return oh5.f0.f319900a;
    }
}

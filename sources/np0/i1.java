package np0;

/* loaded from: classes6.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f313126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313127e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Float f313128f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Float f313129g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f313130h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(u2 u2Var, j2 j2Var, Float f16, Float f17, float f18) {
        super(0);
        this.f313126d = u2Var;
        this.f313127e = j2Var;
        this.f313128f = f16;
        this.f313129g = f17;
        this.f313130h = f18;
    }

    @Override // di5.a
    public Object invoke() {
        j2 j2Var = this.f313127e;
        boolean z16 = j2Var.F;
        u2 u2Var = this.f313126d;
        u2Var.M(z16);
        boolean z17 = j2Var.F;
        Float f16 = this.f313129g;
        Float f17 = this.f313128f;
        if (z17) {
            j2Var.l4(0.5f);
            j2Var.k4(0.25f);
            j2Var.m4(0.25f);
            u2Var.L(0.5f, f17 != null ? Float.valueOf(0.25f) : null, f16 != null ? Float.valueOf(0.25f) : null);
        } else {
            u2Var.L(this.f313130h, f17, f16);
        }
        return oh5.f0.f319900a;
    }
}

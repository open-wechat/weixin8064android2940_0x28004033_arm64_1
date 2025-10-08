package p23;

/* loaded from: classes8.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f323844f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r0 r0Var, int i16, boolean z16) {
        super(0);
        this.f323842d = r0Var;
        this.f323843e = i16;
        this.f323844f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323842d;
        r0Var.x(new k(r0Var, this.f323843e, this.f323844f));
        return oh5.f0.f319900a;
    }
}

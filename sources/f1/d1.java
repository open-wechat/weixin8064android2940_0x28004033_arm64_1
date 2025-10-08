package f1;

/* loaded from: classes12.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f224996d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f224997e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f224998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(c5 c5Var, y1.d0 d0Var, boolean z16) {
        super(0);
        this.f224996d = c5Var;
        this.f224997e = d0Var;
        this.f224998f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        p1.e(this.f224996d, this.f224997e, !this.f224998f);
        return Boolean.TRUE;
    }
}

package cp0;

/* loaded from: classes6.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f204896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204899g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(a7 a7Var, pq0.a0 a0Var, i1 i1Var, pq0.r rVar) {
        super(0);
        this.f204896d = a7Var;
        this.f204897e = a0Var;
        this.f204898f = i1Var;
        this.f204899g = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        a7 a7Var = this.f204896d;
        a7Var.J();
        this.f204897e.b(a7Var.getCurrentSpeed());
        i1 i1Var = this.f204898f;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new k2(i1Var, this.f204899g, null), 3, null);
        return oh5.f0.f319900a;
    }
}

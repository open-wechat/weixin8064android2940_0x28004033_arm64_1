package eb5;

/* loaded from: classes14.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wa5.n f220148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f220149f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(a1 a1Var, wa5.n nVar, long j16) {
        super(0);
        this.f220147d = a1Var;
        this.f220148e = nVar;
        this.f220149f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        a1 a1Var = this.f220147d;
        sb6.append(a1Var.f220152b);
        sb6.append(". fling. end. offset=");
        sb6.append(wa5.m.e(a1Var.f220170t.f390269b));
        sb6.append(", bounds=");
        sb6.append(wa5.o.e(this.f220148e));
        sb6.append(", velocity=");
        sb6.append(wa5.m.e(this.f220149f));
        return sb6.toString();
    }
}

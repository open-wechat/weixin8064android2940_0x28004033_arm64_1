package h1;

/* loaded from: classes12.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f257704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f257705e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f257706f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(int i16, o2.m1 m1Var, int i17) {
        super(1);
        this.f257704d = i16;
        this.f257705e = m1Var;
        this.f257706f = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o2.m1 m1Var = this.f257705e;
        o2.l1.b(layout, this.f257705e, fi5.d.b((this.f257704d - m1Var.f316012d) / 2.0f), fi5.d.b((this.f257706f - m1Var.f316013e) / 2.0f), 0.0f, 4, null);
        return oh5.f0.f319900a;
    }
}

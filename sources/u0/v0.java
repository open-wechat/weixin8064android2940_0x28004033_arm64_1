package u0;

/* loaded from: classes12.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2.m1 f368669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f368670e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f368671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(o2.m1 m1Var, long j16, long j17) {
        super(1);
        this.f368669d = m1Var;
        this.f368670e = j16;
        this.f368671f = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o2.m1 m1Var = this.f368669d;
        int i16 = i3.m.f266506c;
        long j16 = this.f368670e;
        long j17 = this.f368671f;
        o2.l1.b(layout, m1Var, ((int) (j17 >> 32)) + ((int) (j16 >> 32)), i3.m.b(j17) + i3.m.b(j16), 0.0f, 4, null);
        return oh5.f0.f319900a;
    }
}

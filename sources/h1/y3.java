package h1;

/* loaded from: classes12.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f257933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2.o1 f257934e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Float f257935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f257936g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f257937h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f257938i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(long j16, w2.o1 o1Var, Float f16, di5.p pVar, int i16, int i17) {
        super(2);
        this.f257933d = j16;
        this.f257934e = o1Var;
        this.f257935f = f16;
        this.f257936g = pVar;
        this.f257937h = i16;
        this.f257938i = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        b4.b(this.f257933d, this.f257934e, this.f257935f, this.f257936g, (j1.o) obj, this.f257937h | 1, this.f257938i);
        return oh5.f0.f319900a;
    }
}

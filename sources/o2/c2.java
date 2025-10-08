package o2;

/* loaded from: classes12.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f315970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1.t f315971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f315972f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f315973g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f315974h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(i2 i2Var, v1.t tVar, di5.p pVar, int i16, int i17) {
        super(2);
        this.f315970d = i2Var;
        this.f315971e = tVar;
        this.f315972f = pVar;
        this.f315973g = i16;
        this.f315974h = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        d2.a(this.f315970d, this.f315971e, this.f315972f, (j1.o) obj, this.f315973g | 1, this.f315974h);
        return oh5.f0.f319900a;
    }
}

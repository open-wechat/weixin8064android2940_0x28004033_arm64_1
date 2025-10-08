package h1;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f257628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a5 f257629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f257630f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f257631g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f257632h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f257633i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(i iVar, a5 a5Var, p1 p1Var, di5.p pVar, int i16, int i17) {
        super(2);
        this.f257628d = iVar;
        this.f257629e = a5Var;
        this.f257630f = p1Var;
        this.f257631g = pVar;
        this.f257632h = i16;
        this.f257633i = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        q0.a(this.f257628d, this.f257629e, this.f257630f, this.f257631g, (j1.o) obj, this.f257632h | 1, this.f257633i);
        return oh5.f0.f319900a;
    }
}

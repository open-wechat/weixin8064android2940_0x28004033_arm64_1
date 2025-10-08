package f1;

/* loaded from: classes12.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f225113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f225115f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f225116g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(v1.t tVar, g1.y0 y0Var, di5.p pVar, int i16) {
        super(2);
        this.f225113d = tVar;
        this.f225114e = y0Var;
        this.f225115f = pVar;
        this.f225116g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f225116g | 1;
        g1.y0 y0Var = this.f225114e;
        di5.p pVar = this.f225115f;
        p1.b(this.f225113d, y0Var, pVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

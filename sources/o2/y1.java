package o2;

/* loaded from: classes12.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f316067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f316068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f316069f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f316070g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(v1.t tVar, di5.p pVar, int i16, int i17) {
        super(2);
        this.f316067d = tVar;
        this.f316068e = pVar;
        this.f316069f = i16;
        this.f316070g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f316069f | 1;
        d2.b(this.f316067d, this.f316068e, (j1.o) obj, i16, this.f316070g);
        return oh5.f0.f319900a;
    }
}

package k3;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f285857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1.t f285858e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f285859f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f285860g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f285861h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(di5.l lVar, v1.t tVar, di5.l lVar2, int i16, int i17) {
        super(2);
        this.f285857d = lVar;
        this.f285858e = tVar;
        this.f285859f = lVar2;
        this.f285860g = i16;
        this.f285861h = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        f0.a(this.f285857d, this.f285858e, this.f285859f, (j1.o) obj, this.f285860g | 1, this.f285861h);
        return oh5.f0.f319900a;
    }
}

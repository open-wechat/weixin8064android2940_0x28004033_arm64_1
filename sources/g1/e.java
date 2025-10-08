package g1;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f234807d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f234808e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3.e f234809f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f234810g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v1.t f234811h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.p f234812i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f234813m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, boolean z16, h3.e eVar, boolean z17, v1.t tVar, di5.p pVar, int i16) {
        super(2);
        this.f234807d = j16;
        this.f234808e = z16;
        this.f234809f = eVar;
        this.f234810g = z17;
        this.f234811h = tVar;
        this.f234812i = pVar;
        this.f234813m = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        i.c(this.f234807d, this.f234808e, this.f234809f, this.f234810g, this.f234811h, this.f234812i, (j1.o) obj, this.f234813m | 1);
        return oh5.f0.f319900a;
    }
}

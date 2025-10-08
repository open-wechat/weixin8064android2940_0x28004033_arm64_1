package g1;

/* loaded from: classes12.dex */
public final class a extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f234777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f234778e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h3.e f234779f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f234780g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f234781h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(v1.t tVar, boolean z16, h3.e eVar, boolean z17, int i16) {
        super(2);
        this.f234777d = tVar;
        this.f234778e = z16;
        this.f234779f = eVar;
        this.f234780g = z17;
        this.f234781h = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        i.a(this.f234777d, this.f234778e, this.f234779f, this.f234780g, (j1.o) obj, this.f234781h | 1);
        return oh5.f0.f319900a;
    }
}

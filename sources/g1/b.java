package g1;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f234787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f234788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f234789f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f234790g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j16, m mVar, di5.p pVar, int i16) {
        super(2);
        this.f234787d = j16;
        this.f234788e = mVar;
        this.f234789f = pVar;
        this.f234790g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        i.b(this.f234787d, this.f234788e, this.f234789f, (j1.o) obj, this.f234790g | 1);
        return oh5.f0.f319900a;
    }
}

package g1;

/* loaded from: classes12.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f234783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3.e f234784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f234785f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f234786g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(boolean z16, h3.e eVar, y0 y0Var, int i16) {
        super(2);
        this.f234783d = z16;
        this.f234784e = eVar;
        this.f234785f = y0Var;
        this.f234786g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f234786g | 1;
        h3.e eVar = this.f234784e;
        y0 y0Var = this.f234785f;
        c1.a(this.f234783d, eVar, y0Var, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

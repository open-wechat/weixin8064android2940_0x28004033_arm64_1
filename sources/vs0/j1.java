package vs0;

/* loaded from: classes6.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f385803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f385804e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f385805f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f385806g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(di5.a aVar, di5.a aVar2, di5.p pVar, int i16) {
        super(2);
        this.f385803d = aVar;
        this.f385804e = aVar2;
        this.f385805f = pVar;
        this.f385806g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f385806g | 1;
        di5.a aVar = this.f385804e;
        di5.p pVar = this.f385805f;
        k1.f(this.f385803d, aVar, pVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

package b1;

/* loaded from: classes12.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f10584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10586f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, int i16, int i17) {
        super(2);
        this.f10584d = b0Var;
        this.f10585e = i16;
        this.f10586f = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f10586f | 1;
        this.f10584d.a(this.f10585e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

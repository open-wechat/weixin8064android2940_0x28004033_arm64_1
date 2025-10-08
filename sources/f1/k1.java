package f1;

/* loaded from: classes12.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f225138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f225139f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(g1.y0 y0Var, boolean z16, int i16) {
        super(2);
        this.f225137d = y0Var;
        this.f225138e = z16;
        this.f225139f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f225139f | 1;
        p1.d(this.f225137d, this.f225138e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

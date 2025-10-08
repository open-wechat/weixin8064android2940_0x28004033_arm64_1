package w0;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0.o f388017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f388019f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(y0.o oVar, j1.u2 u2Var, int i16) {
        super(2);
        this.f388017d = oVar;
        this.f388018e = u2Var;
        this.f388019f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f388019f | 1;
        d0.a(this.f388017d, this.f388018e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

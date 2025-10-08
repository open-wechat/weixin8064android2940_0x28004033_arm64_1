package v0;

/* loaded from: classes12.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f377626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f377627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f377628f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f377629g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f377630h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(kotlin.jvm.internal.h0 h0Var, float f16, k kVar, q qVar, di5.l lVar) {
        super(1);
        this.f377626d = h0Var;
        this.f377627e = f16;
        this.f377628f = kVar;
        this.f377629g = qVar;
        this.f377630h = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f377626d.f292782d;
        kotlin.jvm.internal.o.d(obj2);
        y1.d((n) obj2, jLongValue, this.f377627e, this.f377628f, this.f377629g, this.f377630h);
        return oh5.f0.f319900a;
    }
}

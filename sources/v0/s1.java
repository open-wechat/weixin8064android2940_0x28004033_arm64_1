package v0;

/* loaded from: classes12.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f377604d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f377605e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f377606f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f377607g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f377608h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f377609i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f377610m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(kotlin.jvm.internal.h0 h0Var, Object obj, k kVar, v vVar, q qVar, float f16, di5.l lVar) {
        super(1);
        this.f377604d = h0Var;
        this.f377605e = obj;
        this.f377606f = kVar;
        this.f377607g = vVar;
        this.f377608h = qVar;
        this.f377609i = f16;
        this.f377610m = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Object obj2 = this.f377605e;
        k kVar = this.f377606f;
        n nVar = new n(obj2, kVar.d(), this.f377607g, jLongValue, kVar.f(), jLongValue, true, new r1(this.f377608h));
        y1.d(nVar, jLongValue, this.f377609i, this.f377606f, this.f377608h, this.f377610m);
        this.f377604d.f292782d = nVar;
        return oh5.f0.f319900a;
    }
}

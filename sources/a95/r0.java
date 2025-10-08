package a95;

/* loaded from: classes13.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1941e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i95.e f1942f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1943g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(a1 a1Var, int i16, i95.e eVar, int i17) {
        super(2);
        this.f1940d = a1Var;
        this.f1941e = i16;
        this.f1942f = eVar;
        this.f1943g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zA;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).longValue();
        m95.d dVar = ((h95.e) this.f1940d.f1814d.f236924g.getValue()).f260209n;
        if (dVar != null) {
            a1 a1Var = this.f1940d;
            int i16 = this.f1941e;
            zA = a1.a(a1Var, i16, dVar, new q0(a1Var, iIntValue, this.f1942f, i16, this.f1943g));
        } else {
            zA = false;
        }
        return Boolean.valueOf(zA);
    }
}

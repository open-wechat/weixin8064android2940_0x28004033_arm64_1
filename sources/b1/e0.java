package b1;

/* loaded from: classes12.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f10636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f10637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10638f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(q qVar, r1 r1Var, int i16) {
        super(2);
        this.f10636d = qVar;
        this.f10637e = r1Var;
        this.f10638f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f10638f | 1;
        k0.b(this.f10636d, this.f10637e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}

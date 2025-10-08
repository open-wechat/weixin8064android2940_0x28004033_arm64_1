package o2;

/* loaded from: classes12.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f315981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(i2 i2Var) {
        super(2);
        this.f315981d = i2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q2.w wVar = (q2.w) obj;
        di5.p it = (di5.p) obj2;
        kotlin.jvm.internal.o.g(wVar, "$this$null");
        kotlin.jvm.internal.o.g(it, "it");
        p0 p0VarA = this.f315981d.a();
        wVar.L(new m0(p0VarA, it, p0VarA.f316039l));
        return oh5.f0.f319900a;
    }
}

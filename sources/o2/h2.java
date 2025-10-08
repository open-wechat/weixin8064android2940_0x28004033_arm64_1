package o2;

/* loaded from: classes12.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f315983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(i2 i2Var) {
        super(2);
        this.f315983d = i2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q2.w wVar = (q2.w) obj;
        i2 it = (i2) obj2;
        kotlin.jvm.internal.o.g(wVar, "$this$null");
        kotlin.jvm.internal.o.g(it, "it");
        p0 p0Var = wVar.L;
        i2 i2Var = this.f315983d;
        if (p0Var == null) {
            p0Var = new p0(wVar, i2Var.f315988a);
            wVar.L = p0Var;
        }
        i2Var.f315989b = p0Var;
        i2Var.a().b();
        p0 p0VarA = i2Var.a();
        l2 value = i2Var.f315988a;
        kotlin.jvm.internal.o.g(value, "value");
        if (p0VarA.f316030c != value) {
            p0VarA.f316030c = value;
            p0VarA.a(0);
        }
        return oh5.f0.f319900a;
    }
}

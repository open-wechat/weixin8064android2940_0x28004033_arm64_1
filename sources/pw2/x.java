package pw2;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f331347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 f0Var) {
        super(2);
        this.f331347d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        iw2.i result = (iw2.i) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        if (zBooleanValue) {
            f0 f0Var = this.f331347d;
            j jVar = f0Var.f331273b;
            jVar.getClass();
            ah0.v.V(new f(jVar, result));
            ah0.v.V(new t(f0Var));
        }
        return oh5.f0.f319900a;
    }
}

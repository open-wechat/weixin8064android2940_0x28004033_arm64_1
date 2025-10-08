package pw2;

/* loaded from: classes9.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f331349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f0 f0Var) {
        super(2);
        this.f331349d = f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        iw2.i result = (iw2.i) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        if (zBooleanValue) {
            j jVar = this.f331349d.f331273b;
            jVar.getClass();
            ah0.v.V(new h(jVar, result));
        }
        return oh5.f0.f319900a;
    }
}

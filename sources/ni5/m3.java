package ni5;

/* loaded from: classes14.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f311716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(n3 n3Var) {
        super(0);
        this.f311716d = n3Var;
    }

    @Override // di5.a
    public Object invoke() {
        n3 n3Var = this.f311716d;
        ti5.q1 q1VarB = n3Var.q().l().b();
        if (q1VarB != null) {
            return q1VarB;
        }
        ti5.o1 o1VarL = n3Var.q().l();
        int i16 = ui5.k.Z0;
        ui5.k kVar = ui5.i.f373303a;
        return wj5.h.d(o1VarL, kVar, kVar);
    }
}

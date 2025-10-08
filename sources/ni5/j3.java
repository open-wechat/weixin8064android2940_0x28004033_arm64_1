package ni5;

/* loaded from: classes14.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k3 f311689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(k3 k3Var) {
        super(0);
        this.f311689d = k3Var;
    }

    @Override // di5.a
    public Object invoke() {
        k3 k3Var = this.f311689d;
        ti5.p1 p1VarC = k3Var.q().l().c();
        if (p1VarC != null) {
            return p1VarC;
        }
        ti5.o1 o1VarL = k3Var.q().l();
        int i16 = ui5.k.Z0;
        return wj5.h.c(o1VarL, ui5.i.f373303a);
    }
}

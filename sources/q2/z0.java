package q2;

/* loaded from: classes12.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f332524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2.u f332525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c1 c1Var, a2.u uVar) {
        super(0);
        this.f332524d = c1Var;
        this.f332525e = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f332524d;
        o oVar = (o) c1Var.f332368y[0];
        a2.u uVar = this.f332525e;
        if (oVar == null) {
            c1Var.v0(uVar);
        } else {
            oVar.c(uVar);
        }
        return oh5.f0.f319900a;
    }
}

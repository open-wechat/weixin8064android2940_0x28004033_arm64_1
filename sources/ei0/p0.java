package ei0;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(v0 v0Var) {
        super(0);
        this.f221465d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f221465d;
        wm0.o oVar = v0Var.f221507v;
        if (oVar != null) {
            ((wm0.b) oVar).H();
        }
        wm0.o oVar2 = v0Var.f221507v;
        if (oVar2 != null) {
            oVar2.release();
        }
        return oh5.f0.f319900a;
    }
}

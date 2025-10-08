package ri0;

/* loaded from: classes13.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f346211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(u1 u1Var) {
        super(0);
        this.f346211d = u1Var;
    }

    @Override // di5.a
    public Object invoke() {
        u1 u1Var = this.f346211d;
        w1 w1Var = u1Var.f346243o;
        if (w1Var != null) {
            w1Var.a();
        }
        um0.h hVar = u1Var.f346240i;
        if (hVar != null) {
            um0.i.f374260a.s(hVar);
        }
        if (u1Var.f346246r) {
            u1Var.f346240i = null;
            u1Var.f346245q = false;
        }
        u1Var.f346239h.removeCallbacksAndMessages(null);
        u1Var.f346238g.quitSafely();
        return oh5.f0.f319900a;
    }
}

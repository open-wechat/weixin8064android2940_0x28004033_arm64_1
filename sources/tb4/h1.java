package tb4;

/* loaded from: classes13.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n1 f363125d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(n1 n1Var) {
        super(1);
        this.f363125d = n1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        n1 n1Var = this.f363125d;
        if (zBooleanValue) {
            ui3.z.p(n1Var.f363217e, ui3.y.f373237q2, null, 2, null);
        } else if (!n1Var.f363222m.h()) {
            ui3.z.p(n1Var.f363217e, ui3.y.W, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}

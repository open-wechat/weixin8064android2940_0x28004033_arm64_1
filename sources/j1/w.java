package j1;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f275825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f275826e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y0 y0Var, int i16) {
        super(2);
        this.f275825d = y0Var;
        this.f275826e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean z16 = obj2 instanceof d4;
        int i16 = this.f275826e;
        y0 y0Var = this.f275825d;
        if (z16) {
            y0Var.E.m(i16);
            y0Var.J(false, new u(obj2, i16, iIntValue));
        } else if (obj2 instanceof k3) {
            k3 k3Var = (k3) obj2;
            j1 j1Var = k3Var.f275694a;
            if (j1Var != null) {
                j1Var.f275669t = true;
                k3Var.f275694a = null;
            }
            y0Var.E.m(i16);
            y0Var.J(false, new v(obj2, i16, iIntValue));
        }
        return oh5.f0.f319900a;
    }
}

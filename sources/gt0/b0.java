package gt0;

import a1.q0;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f255642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f255642d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f255642d;
        a1.n nVarD = d0Var.d();
        float fE = 0.0f;
        if (nVarD != null) {
            float f16 = ((q0) nVarD).f296b;
            a1.n nVarD2 = d0Var.d();
            if (nVarD2 != null) {
                q0 q0Var = (q0) nVarD2;
                fE = ji5.p.e((-q0Var.f295a) / q0Var.f298d, 0.0f, 1.0f);
            }
            fE = (f16 + fE) - d0Var.e();
        }
        return Float.valueOf(fE);
    }
}

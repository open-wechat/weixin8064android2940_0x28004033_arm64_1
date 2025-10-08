package di1;

import b94.f3;
import b94.g3;
import b94.r4;
import b94.t4;
import f74.k8;
import urgen.ur_0025.UR_1F2B;
import urgen.ur_0025.UR_35B4;
import vj.i9;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final i f211648d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarNa = ((k8) ((i9) bv4.n0.c(i9.class))).Na();
        if (r4VarNa != null) {
            h hVar = h.f211644d;
            b94.v0 v0Var = new b94.v0();
            v0Var.f13520g = hVar;
            UR_1F2B.UR_2D44(((t4) r4VarNa).getCppPointer(), v0Var);
        }
        f3 f3Var = (f3) ((oh5.n) ((k8) ((i9) bv4.n0.c(i9.class))).f226801g).getValue();
        if (f3Var != null) {
            UR_35B4.UR_5DB1(((g3) f3Var).getCppPointer());
        }
        return oh5.f0.f319900a;
    }
}

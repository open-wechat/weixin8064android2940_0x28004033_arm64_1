package f74;

import gf5.bc0;
import urgen.ur_0025.UR_8227;
import urgen.ur_2BA9.UR_882D;
import vj.q8;

/* loaded from: classes9.dex */
public final class f8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f8 f226691d = new f8();

    public f8() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        if (!((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ba()) {
            b94.v1 v1Var = b94.w1.f13530d;
            return (do5.v) UR_8227.UR_9E77();
        }
        b94.u1 u1VarA = b94.w1.f13530d.a();
        if (u1VarA != null) {
            do5.g gVarG0 = ((b94.w1) u1VarA).g0(bc0.TingMusic);
            if (gVarG0 != null) {
                return (do5.v) UR_882D.UR_375A(((do5.i) gVarG0).getCppPointer());
            }
        }
        return null;
    }
}

package vx2;

import ah0.v;
import com.tencent.mm.storage.d3;
import java.util.Objects;
import r53.y3;
import wk5.n0;
import wq4.j80;
import wq4.lq4;
import wq4.uc4;

/* loaded from: classes7.dex */
public final class m implements y3, op4.f {
    @Override // op4.f
    public void A0(String str, int i16, lq4 lq4Var) {
        Objects.toString(lq4Var);
        if (i16 == 0) {
            if (str == null || n0.K(str)) {
                return;
            }
            xx2.j jVarFa = ((q) bv4.n0.c(q.class)).fa();
            if (str == null || n0.K(str)) {
                return;
            }
            v.K("MicroMsg.HashInfo.HashUserNameMapStorage", true, new xx2.g(jVarFa, str));
        }
    }

    @Override // r53.y3
    public void R(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.y3
    public void X(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
        if (uc4Var == null || d3Var == null || !d3Var.u2()) {
            return;
        }
        xx2.j jVarFa = ((q) bv4.n0.c(q.class)).fa();
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        jVarFa.o2(strH1);
    }

    @Override // r53.y3
    public void j0(d3 d3Var, j80 j80Var) {
    }
}

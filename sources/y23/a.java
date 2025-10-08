package y23;

import bv4.n0;
import es1.k;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import oh5.n;
import q23.b1;
import vj.y6;
import vj.z6;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "sendMessageToDevTools";
    }

    @Override // l23.b0
    public void s(a0 data) {
        y6 y6Var;
        o.g(data, "data");
        String strOptString = data.optString("payload");
        l23.e eVar = this.f295323a;
        b1 b1Var = eVar instanceof b1 ? (b1) eVar : null;
        if (b1Var == null || (y6Var = (y6) ((n) b1Var.E).getValue()) == null) {
            return;
        }
        ((k) ((z6) n0.c(z6.class))).ga(y6Var, strOptString);
    }
}

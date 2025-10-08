package jd;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.o4;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.r4;
import com.tencent.mm.plugin.appbrand.page.u2;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public abstract class i implements o4 {
    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean b(String str, qd qdVar, g3 g3Var, r4 r4Var) {
        int iOrdinal = qdVar.ordinal();
        if (iOrdinal == 0) {
            r4Var.a();
            return true;
        }
        if (iOrdinal != 6) {
            return true;
        }
        u2 currentPage = g3Var.getCurrentPage();
        qd qdVar2 = qd.AUTO_RE_LAUNCH;
        g3Var.H(null, currentPage, qdVar2, str, false);
        g3Var.getCurrentPage().C(0L, str, qdVar);
        g3Var.G(null, g3Var.getCurrentPage(), qdVar2);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean c(p5 p5Var, String str) {
        return p5Var != null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public u2 d(String str, qd qdVar, g3 g3Var, Callable callable) {
        return new h(g3Var.getContext(), g3Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean e(String str) {
        return true;
    }
}

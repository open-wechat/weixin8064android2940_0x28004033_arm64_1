package le3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class u extends f0 {
    @Override // le3.f0
    public boolean a(Object obj) {
        String str = ((c0) obj).f297983b;
        return str.startsWith(ke3.b.a("\u00e1\u00b5\u00aa\u00a1\u00b1\u00b1\u0083")) && str.endsWith("$");
    }

    @Override // le3.f0
    public void b(Object obj) {
        c0 c0Var = (c0) obj;
        try {
            String[] strArrF = d0.f(c0Var.f297983b);
            if (strArrF != null) {
                b0.b(a3.f181960a, c0Var.f297982a, strArrF);
            }
        } catch (Throwable th6) {
            m2.n(d0.f297984d, th6, "explained by code.", new Object[0]);
        }
    }
}

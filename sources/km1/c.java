package km1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import wq4.m93;
import wq4.n93;
import wq4.yf5;

/* loaded from: classes2.dex */
public final class c extends s {
    public c(int i16, int i17) {
        m93 m93Var = new m93();
        yf5 n93Var = new n93();
        m93Var.f404781d = i16;
        m93Var.f404782e = i17;
        p(m93Var, n93Var, 1701, "/cgi-bin/mmpay-bin/mktgetmktcardhomepagev2");
        m2.j("MicroMsg.CgiGetMktCardHomePageV3", "offset: " + i16 + ", reqnum: " + i17, null);
    }
}

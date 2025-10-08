package jm1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.o93;
import wq4.p93;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class q extends s {
    public q(int i16, int i17, double d16, double d17) {
        o93 o93Var = new o93();
        yf5 p93Var = new p93();
        o93Var.f406382d = i16;
        o93Var.f406383e = i17;
        o93Var.f406384f = d16;
        o93Var.f406385g = d17;
        p(o93Var, p93Var, 2979, "/cgi-bin/mmpay-bin/mktgetmktinvalidtickethomepage");
        m2.j("MicroMsg.CgiGetMktInvalidTicketHomePage", "offset: %s, reqnum: %s", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}

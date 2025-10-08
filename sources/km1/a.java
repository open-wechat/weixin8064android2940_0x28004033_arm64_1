package km1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import wq4.s43;
import wq4.t43;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class a extends s {
    public a(int i16, int i17, double d16, double d17, int i18, int i19) {
        s43 s43Var = new s43();
        yf5 t43Var = new t43();
        s43Var.f409582d = i16;
        s43Var.f409583e = i17;
        s43Var.f409584f = d16;
        s43Var.f409585g = d17;
        s43Var.f409587i = i19;
        s43Var.f409586h = i18;
        p(s43Var, t43Var, 2619, "/cgi-bin/mmpay-bin/mktgetcouponhomepage");
        m2.j("MicroMsg.CgiGetCouponHomePage", "offset: " + i16 + ", reqnum: " + i17, null);
    }
}

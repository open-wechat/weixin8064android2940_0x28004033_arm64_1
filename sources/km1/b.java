package km1;

import com.tencent.mm.sdk.platformtools.m2;
import jm1.s;
import wq4.g93;
import wq4.h93;
import wq4.yf5;

/* loaded from: classes4.dex */
public final class b extends s {
    public b(int i16, int i17, double d16, double d17, int i18) {
        g93 g93Var = new g93();
        yf5 h93Var = new h93();
        g93Var.f399729d = i16;
        g93Var.f399730e = i17;
        g93Var.f399731f = d16;
        g93Var.f399732g = d17;
        g93Var.f399733h = i18;
        p(g93Var, h93Var, 2833, "/cgi-bin/mmpay-bin/mktgetmembercardhomepage");
        m2.j("MicroMsg.CgiGetMemberCardHomePage", "offset: " + i16 + ", reqnum: " + i17, null);
    }
}

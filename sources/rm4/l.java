package rm4;

import bv4.n0;
import com.tencent.mm.plugin.wallet_core.utils.d1;
import com.tencent.mm.plugin.wallet_core.utils.h1;
import com.tencent.mm.plugin.wallet_core.utils.o;
import com.tencent.mm.plugin.wallet_core.utils.q;
import mq4.r;
import rd5.t0;
import s53.a0;
import s53.d0;
import s53.e0;

/* loaded from: classes7.dex */
public class l implements a0 {
    @Override // s53.a0
    public void T0(e0 e0Var, d0 d0Var) {
        q qVar;
        ((com.tencent.mm.plugin.wxpay.g) n0.c(com.tencent.mm.plugin.wxpay.g.class)).getClass();
        if (vs4.c.f385908d || e0Var == null || d0Var == null || d0Var.f351946c == null) {
            return;
        }
        qVar = new q();
        String str = d0Var.f351945b;
        str.getClass();
        switch (str) {
            case "delete":
                qVar.a(d0Var.f351946c, o.f170920f);
                h1.f170868a.d(d0Var.f351946c, d1.f170837h);
                break;
            case "insert":
                qVar.a(d0Var.f351946c, o.f170919e);
                h1.f170868a.d(d0Var.f351946c, d1.f170834e);
                d73.g gVar = (d73.g) ((r) n0.c(r.class));
                gVar.getClass();
                ((t0) t0.f344539d).h(new d73.f(gVar, d0Var), "PayPlugin_Msg_Handler");
                break;
            case "update":
                qVar.a(d0Var.f351946c, o.f170921g);
                h1.f170868a.d(d0Var.f351946c, d1.f170836g);
                break;
        }
    }
}

package ti1;

import com.tencent.mm.autogen.events.GetCardCountEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h9;
import nt0.l8;
import nt0.n8;
import nt0.w1;
import tq4.jg;
import tq4.kg;
import tq4.rh;
import wq4.qe6;

/* loaded from: classes9.dex */
public class b implements tf1.j {
    @Override // tf1.j
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        qe6 qe6Var = kgVar.f366612a;
        if ((qe6Var.f408225d & 2) != 0) {
            wq4.i1 i1Var = qe6Var.f408227f;
            if (!z16) {
                n8.b().b(i1Var.f401237n);
            }
            rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
            String strS = w1.s();
            ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
            l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, true));
            if (i1Var.f401232f != 0) {
                ((h9) n8.b().z()).x0(i1Var.f401232f + "@qqim", 3);
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Na(i1Var.f401232f, 3);
        } else {
            m2.s("MicroMsg.BigBallAuthHandle", "summerauth updateProfile acctsect not set!", null);
        }
        if (z16) {
            GetCardCountEvent getCardCountEvent = new GetCardCountEvent();
            getCardCountEvent.f51727g.f213151a = false;
            getCardCountEvent.e();
        } else {
            rg0.j1.e().j(new a(this));
        }
        com.tencent.mm.plugin.report.service.c1.e(2, 8);
    }

    @Override // tf1.j
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String strS = w1.s();
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, true));
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Na(i16, 3);
        ((h9) n8.b().z()).x0(rhVar.f366661a.f404973h, 2);
        if (i16 != 0) {
            ((h9) n8.b().z()).x0(i16 + "@qqim", 3);
        }
    }
}

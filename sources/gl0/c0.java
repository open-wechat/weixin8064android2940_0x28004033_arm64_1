package gl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import wq4.b4;

/* loaded from: classes11.dex */
public final class c0 implements co4.o {

    /* renamed from: a */
    public final /* synthetic */ t0 f254086a;

    public c0(t0 t0Var) {
        this.f254086a = t0Var;
    }

    public void a(b4 b4Var) {
        if (b4Var != null && com.tencent.mm.sdk.platformtools.a3.f181967h) {
            t0 t0Var = this.f254086a;
            t0Var.i().collectAddMsg(b4Var);
            t0Var.f254218f.collectAddMsg(b4Var);
            if (t0Var.f254218f.getAccMainProcStandByAddNsgGroup().keySet().size() >= (nl.k.j(nl.k.N, null, 1, null) ? 5 : 3)) {
                com.tencent.mm.booter.n.b("light_push_too_many_msg_group");
            }
            t0Var.h();
        }
    }

    public void b(int i16, byte[] bArr) {
        t0 t0Var = this.f254086a;
        if (i16 == 120) {
            t0Var.i().setAccAllVoipCount(t0Var.i().getAccAllVoipCount() + 1);
            AccProcLifeStats accProcLifeStats = t0Var.f254218f;
            accProcLifeStats.setAccAllVoipCount(accProcLifeStats.getAccAllVoipCount() + 1);
        }
        if (com.tencent.mm.sdk.platformtools.a3.f181967h) {
            if (i16 == 120) {
                t0Var.i().setAccMainProcStandByVoipCount(t0Var.i().getAccMainProcStandByVoipCount() + 1);
                AccProcLifeStats accProcLifeStats2 = t0Var.f254218f;
                accProcLifeStats2.setAccMainProcStandByVoipCount(accProcLifeStats2.getAccMainProcStandByVoipCount() + 1);
            } else {
                if (i16 != 268369921) {
                    return;
                }
                t0Var.i().setAccMainProcStandByMsgCount(t0Var.i().getAccMainProcStandByMsgCount() + 1);
                AccProcLifeStats accProcLifeStats3 = t0Var.f254218f;
                accProcLifeStats3.setAccMainProcStandByMsgCount(accProcLifeStats3.getAccMainProcStandByMsgCount() + 1);
                if (t0Var.f254218f.getAccMainProcStandByMsgCount() >= 3) {
                    com.tencent.mm.booter.n.b("light_push_too_many_push");
                }
            }
        }
    }
}

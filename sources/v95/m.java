package v95;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f380506d;

    public m(n nVar) {
        this.f380506d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f380506d;
        m2.j("MicroMsg.WcPayKeyBoard", "out of time, clean enterPayAmount:%s", nVar.f380507d.L);
        WcPayKeyboard wcPayKeyboard = nVar.f380507d;
        wcPayKeyboard.L = "";
        u uVar = wcPayKeyboard.H;
        if (uVar != null) {
            vm4.j jVar = ((gf4.f) uVar).f238059a;
            if (jVar != null) {
                jVar.b(0, "#outtime");
            }
            if (wcPayKeyboard.N == null) {
                g0.INSTANCE.c(29733, 3, 1);
            }
        }
    }
}

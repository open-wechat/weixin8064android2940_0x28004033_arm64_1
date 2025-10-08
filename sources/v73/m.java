package v73;

import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.s1;
import com.tencent.mm.plugin.multitalk.model.v0;
import com.tencent.mm.sdk.platformtools.m2;
import k83.e4;

/* loaded from: classes13.dex */
public class m implements Runnable {
    public m(n nVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        if (e3.sa().A()) {
            v0 v0VarSa = e3.sa();
            if (v0VarSa.S.f14646b) {
                m2.j("MicroMsg.MT.MultiTalkManager", "no allow to show main ui", null);
                v0VarSa.L();
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16 && e3.sa().f141368s == e4.Inviting) {
                m2.j("MicroMsg.MultiTalkAppForegroundListener", "multitalk resume on app foreground", null);
                v0 v0VarSa2 = e3.sa();
                if (v0VarSa2.f141380y0 != null) {
                    m2.j("MicroMsg.MT.MultiTalkManager", "on multitalk resume", null);
                    s1 s1Var = v0VarSa2.f141380y0;
                    v0VarSa2.e(s1Var.f141326a, s1Var.f141327b);
                    v0VarSa2.L();
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.MultiTalkAppForegroundListener", "do not need resume multitalk ", null);
    }
}

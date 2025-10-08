package bh3;

import com.tencent.mm.autogen.events.NeedVerifyQQEvent;
import nt0.z9;

/* loaded from: classes6.dex */
public class j3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NeedVerifyQQEvent f16032d;

    /* renamed from: e */
    public final /* synthetic */ m3 f16033e;

    public j3(m3 m3Var, NeedVerifyQQEvent needVerifyQQEvent) {
        this.f16033e = m3Var;
        this.f16032d = needVerifyQQEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f16032d.f51863h.f213770a;
        m3 m3Var = this.f16033e;
        if (!z16) {
            l3 l3Var = m3Var.f16053d;
            if (l3Var != null) {
                l3Var.getClass();
                return;
            }
            return;
        }
        m3Var.getClass();
        if (System.currentTimeMillis() - m3.f16052f <= 600000 || !rg0.j1.b().m()) {
            return;
        }
        rg0.j1.d().g(new z9(new k3(m3Var), null));
    }
}

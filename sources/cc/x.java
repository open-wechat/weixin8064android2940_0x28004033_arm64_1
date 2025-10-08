package cc;

import bv4.n0;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class x implements Runnable {
    public x(y yVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m2.j("MicroMsg.WxKindaApiFeatureService", "kinda onAccountInitialized", null);
            if (((vg0.c) j1.p().a()).a() && ((mq4.p) n0.c(mq4.p.class)).isKindaEnabled()) {
                m2.j("MicroMsg.WxKindaApiFeatureService", "kinda onAccountInitialized, restart begin", null);
                KindaApp.appKinda().applicationRestart();
                m2.j("MicroMsg.WxKindaApiFeatureService", "kinda onAccountInitialized, restart done", null);
            }
        } catch (Exception | UnsatisfiedLinkError e16) {
            m2.n("MicroMsg.WxKindaApiFeatureService", e16, "", new Object[0]);
        }
    }
}

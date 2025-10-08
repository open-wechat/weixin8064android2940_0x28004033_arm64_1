package wh0;

import com.qcloud.qvb.XNet;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391952d;

    public b(p pVar) {
        this.f391952d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f391952d.T.d();
        XNet.destroy();
        j1.n().d(this.f391952d.V);
        this.f391952d.f391992v = true;
        p pVar = this.f391952d;
        pVar.R = false;
        p.a(pVar);
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper stopP2pService", null);
    }
}

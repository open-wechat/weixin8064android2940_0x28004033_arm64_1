package t33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ d f360549e;

    public a(d dVar) {
        this.f360549e = dVar;
    }

    @Override // de5.g
    public String getKey() {
        return "MagicBrushDownloadWorker#TimerTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f360549e;
        m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "call cdndownload time out taskid:%s,timeout:%d,uri:%s", dVar.f360565s, Integer.valueOf(dVar.f360563q), this.f360549e.f360557h);
        if (this.f360549e.f360555f) {
            m2.e("MicroMsg.MagicBrushCDNDownloadWorker", "call cdndownload time out already callback", null);
        } else {
            this.f360549e.f360555f = true;
            d dVar2 = this.f360549e;
            dVar2.f360553d.d(dVar2.f360560n, dVar2.f360557h, "fail:time out", 5);
        }
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskTimeout.name(), 1, null, 0.01f);
        c(true);
    }
}

package t33;

import bv4.n0;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class f extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ j f360568e;

    public f(j jVar) {
        this.f360568e = jVar;
    }

    @Override // de5.g
    public String getKey() {
        return "MagicBrushDownloadWorker#TimerTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f360568e;
        m2.e("MicroMsg.MagicBrushDownloadWorker", "call cronet time out taskid:%s,timeout:%d,url:%s", jVar.f360589t, Integer.valueOf(jVar.f360586q), this.f360568e.f360582m);
        if (this.f360568e.f360580h) {
            m2.e("MicroMsg.MagicBrushDownloadWorker", "call cronet time out already callback", null);
        } else {
            this.f360568e.f360580h = true;
            j jVar2 = this.f360568e;
            jVar2.f360578f.d(jVar2.f360583n, jVar2.f360582m, "fail:time out", 5);
        }
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskTimeout.name(), 1, null, 0.01f);
        if (x8.K0(this.f360568e.f360590u)) {
            return;
        }
        CronetLogic.cancelCronetTask(this.f360568e.f360590u);
    }
}

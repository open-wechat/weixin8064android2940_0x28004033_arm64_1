package l41;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f295646d;

    public d(i iVar) {
        this.f295646d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j(this.f295646d.f295653a, "run#mScanWorkaroundTask", null);
        h hVar = this.f295646d.f295663k;
        if (!this.f295646d.f295657e.get() || hVar == null) {
            return;
        }
        m2.j(this.f295646d.f295653a, "run#mScanWorkaroundTask, stopBleScan", null);
        k41.m mVar = k41.m.f286144e;
        if (this.f295646d.d().f286164a == 0) {
            synchronized (this.f295646d) {
                m2.j(this.f295646d.f295653a, "run#mScanWorkaroundTask, startBleScanLocked", null);
                i iVar = this.f295646d;
                k41.d dVar = h.f295649d;
                if (dVar != hVar.f295650a) {
                    hVar = new h(dVar, hVar.f295651b, hVar.f295652c);
                }
                iVar.c(hVar);
            }
        }
    }
}

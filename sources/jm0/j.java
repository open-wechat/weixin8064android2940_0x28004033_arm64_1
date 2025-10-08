package jm0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f280976d;

    public j(l lVar) {
        this.f280976d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f280976d;
        synchronized (lVar.f280963i) {
            if (lVar.f280961g || lVar.f280962h || 0 == lVar.f280984p) {
                m2.j(lVar.f280978j, "finishEncode() already finish " + lVar.hashCode() + ", isFinishEncode:" + lVar.f280961g + ", isRelease:" + lVar.f280962h + ", startTime:" + lVar.f280984p, null);
                return;
            }
            try {
                m2.j(this.f280976d.f280978j, "finishEncode() hash:" + this.f280976d.hashCode() + "  isFinishEncode:" + this.f280976d.f280961g + "  startTime:" + this.f280976d.f280984p, null);
                this.f280976d.f280979k.w();
                this.f280976d.f280961g = true;
                l.f(this.f280976d);
            } catch (Exception e16) {
                m2.n(this.f280976d.f280978j, e16, "finishEncode " + this.f280976d.hashCode() + " \n signalEndOfInputStream error:" + e16.getMessage(), new Object[0]);
            }
        }
    }
}

package jm0;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f280977d;

    public k(l lVar) {
        this.f280977d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f280977d;
        synchronized (lVar.f280963i) {
            if (lVar.f280962h) {
                m2.j(lVar.f280978j, "releaseEncoder(), already finished " + lVar.hashCode(), null);
                return;
            }
            try {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                m2.j(this.f280977d.f280978j, "releaseEncoder() start " + this.f280977d.hashCode(), null);
                di5.a aVar = this.f280977d.f280958d;
                if (aVar != null) {
                    aVar.invoke();
                }
                this.f280977d.f280983o.removeCallbacksAndMessages(null);
                this.f280977d.f280982n.quitSafely();
                this.f280977d.f280979k.y();
                this.f280977d.f280979k.q();
                this.f280977d.c().release();
                this.f280977d.f280962h = true;
                g0.INSTANCE.idkeyStat(985L, 164L, 1L, false);
                m2.j(this.f280977d.f280978j, "releaseEncoder() finish: time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", " + this.f280977d.hashCode(), null);
            } catch (Exception e16) {
                m2.e(this.f280977d.f280978j, "release encoder error " + this.f280977d.hashCode() + " \n " + e16.getMessage(), null);
            }
        }
    }
}

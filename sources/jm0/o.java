package jm0;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p f280988d;

    public o(p pVar) {
        this.f280988d = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f280988d;
        synchronized (pVar.f280963i) {
            if (pVar.f280962h) {
                m2.j(pVar.f280989j, "releaseEncoder(), already finished " + pVar.hashCode(), null);
                return;
            }
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m2.j(this.f280988d.f280989j, "releaseEncoder() start " + this.f280988d.hashCode(), null);
            di5.a aVar = this.f280988d.f280958d;
            if (aVar != null) {
                aVar.invoke();
            }
            this.f280988d.f280992m.quitSafely();
            this.f280988d.f280990k.y();
            this.f280988d.f280990k.q();
            this.f280988d.c().release();
            this.f280988d.f280962h = true;
            g0.INSTANCE.idkeyStat(985L, 166L, 1L, false);
            m2.j(this.f280988d.f280989j, "releaseEncoder() finish: time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", " + this.f280988d.hashCode(), null);
        }
    }
}

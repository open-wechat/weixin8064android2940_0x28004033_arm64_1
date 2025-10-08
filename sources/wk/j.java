package wk;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f392581d;

    public j(t tVar) {
        this.f392581d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.MMAudioRecorder", "stop try stopRecorder, pcmRecorder:%s", this.f392581d.f392661p);
        synchronized (t.f392644x) {
            w wVar = this.f392581d.f392661p;
            if (wVar != null) {
                wVar.l();
                t tVar = this.f392581d;
                tVar.f392661p.f392697y = null;
                tVar.f392661p = null;
            }
        }
        m2.j("MicroMsg.MMAudioRecorder", "stop finish stopRecorder, cost:%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}

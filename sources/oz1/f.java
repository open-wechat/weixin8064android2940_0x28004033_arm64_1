package oz1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f323210d;

    /* renamed from: e */
    public final /* synthetic */ g f323211e;

    public f(g gVar, long j16) {
        this.f323211e = gVar;
        this.f323210d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f323211e.f323212d.f323221o.f323247b) {
            s sVar = this.f323211e.f323212d.f323221o;
            long j16 = this.f323210d;
            boolean z16 = x8.f182599a;
            sVar.j("MicroMsg.FaceVideoRecorder", "hy: connect cost %s ms", Long.valueOf(SystemClock.elapsedRealtime() - j16));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            s sVar2 = this.f323211e.f323212d.f323221o;
            sVar2.f323246a = sVar2.f323260o.a();
            s sVar3 = this.f323211e.f323212d.f323221o;
            sVar3.f323246a.f(sVar3.f323257l);
            s sVar4 = this.f323211e.f323212d.f323221o;
            sVar4.f323246a.w(sVar4.f323258m);
            this.f323211e.f323212d.f323221o.f323246a.v(true);
            h hVar = this.f323211e.f323212d;
            s sVar5 = hVar.f323221o;
            sVar5.f323246a.r(sVar5.f323255j, sVar5.f323256k, hVar.f323218i, hVar.f323219m);
            this.f323211e.f323212d.f323221o.f323246a.setMute(true);
            s sVar6 = this.f323211e.f323212d.f323221o;
            sVar6.f323246a.k(sVar6.f323250e);
            s sVar7 = this.f323211e.f323212d.f323221o;
            sVar7.f323246a.u(sVar7.f323262q);
            s sVar8 = this.f323211e.f323212d.f323221o;
            sVar8.f323249d = q.INITIALIZED;
            sVar8.j("MicroMsg.FaceVideoRecorder", "hy: init in main thread cost %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            Runnable runnable = this.f323211e.f323212d.f323220n;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}

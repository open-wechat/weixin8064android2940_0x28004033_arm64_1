package oz1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f323195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f323196e;

    public a(b bVar, long j16) {
        this.f323196e = bVar;
        this.f323195d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f323196e.f323197d.f323209o.f323247b) {
            s sVar = this.f323196e.f323197d.f323209o;
            long j16 = this.f323195d;
            boolean z16 = x8.f182599a;
            sVar.j("MicroMsg.FaceVideoRecorder", "hy: connect cost %s ms", Long.valueOf(SystemClock.elapsedRealtime() - j16));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            s sVar2 = this.f323196e.f323197d.f323209o;
            sVar2.f323246a = sVar2.f323260o.a();
            s sVar3 = this.f323196e.f323197d.f323209o;
            sVar3.f323246a.f(sVar3.f323257l);
            s sVar4 = this.f323196e.f323197d.f323209o;
            sVar4.f323246a.w(sVar4.f323258m);
            e eVar = this.f323196e.f323197d;
            eVar.f323209o.f323246a.v(eVar.f323206i);
            e eVar2 = this.f323196e.f323197d;
            s sVar5 = eVar2.f323209o;
            sVar5.f323246a.r(sVar5.f323255j, sVar5.f323256k, eVar2.f323207m, eVar2.f323208n);
            this.f323196e.f323197d.f323209o.f323246a.setMute(true);
            s sVar6 = this.f323196e.f323197d.f323209o;
            sVar6.f323246a.k(sVar6.f323250e);
            s sVar7 = this.f323196e.f323197d.f323209o;
            sVar7.f323246a.u(sVar7.f323262q);
            s sVar8 = this.f323196e.f323197d.f323209o;
            sVar8.f323249d = q.INITIALIZED;
            sVar8.j("MicroMsg.FaceVideoRecorder", "hy: init in main thread cost %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }
}

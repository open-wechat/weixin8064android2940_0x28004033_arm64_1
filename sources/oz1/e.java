package oz1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f323201d;

    /* renamed from: e */
    public final /* synthetic */ int f323202e;

    /* renamed from: f */
    public final /* synthetic */ int f323203f;

    /* renamed from: g */
    public final /* synthetic */ boolean f323204g;

    /* renamed from: h */
    public final /* synthetic */ int f323205h;

    /* renamed from: i */
    public final /* synthetic */ boolean f323206i;

    /* renamed from: m */
    public final /* synthetic */ int f323207m;

    /* renamed from: n */
    public final /* synthetic */ int f323208n;

    /* renamed from: o */
    public final /* synthetic */ s f323209o;

    public e(s sVar, int i16, int i17, int i18, boolean z16, int i19, boolean z17, int i26, int i27) {
        this.f323209o = sVar;
        this.f323201d = i16;
        this.f323202e = i17;
        this.f323203f = i18;
        this.f323204g = z16;
        this.f323205h = i19;
        this.f323206i = z17;
        this.f323207m = i26;
        this.f323208n = i27;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar;
        this.f323209o.j("MicroMsg.FaceVideoRecorder", "hy: initRecorder runnable exec.", new Object[0]);
        int i16 = this.f323201d;
        if (i16 == 90 || i16 == 270) {
            this.f323209o.j("MicroMsg.FaceVideoRecorder", "hy: need make width and height upside down", new Object[0]);
            s sVar2 = this.f323209o;
            sVar2.f323255j = this.f323202e;
            sVar2.f323256k = this.f323203f;
        } else {
            s sVar3 = this.f323209o;
            sVar3.f323255j = this.f323203f;
            sVar3.f323256k = this.f323202e;
        }
        synchronized (this.f323209o.f323247b) {
            sVar = this.f323209o;
            sVar.f323250e = this.f323201d;
            sVar.f323251f = this.f323204g;
            sVar.f323252g = this.f323205h;
        }
        s.a(sVar);
        s.b(this.f323209o);
        s.c(this.f323209o);
        if (!a3.q()) {
            this.f323209o.j("MicroMsg.FaceVideoRecorder", "hy: not init.", new Object[0]);
            x3.h(new b(this));
            return;
        }
        synchronized (this.f323209o.f323247b) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            s sVar4 = this.f323209o;
            sVar4.f323246a = sVar4.f323260o.a();
            s sVar5 = this.f323209o;
            sVar5.f323246a.f(sVar5.f323257l);
            s sVar6 = this.f323209o;
            sVar6.f323246a.w(sVar6.f323258m);
            this.f323209o.f323246a.v(this.f323206i);
            s sVar7 = this.f323209o;
            sVar7.f323246a.r(sVar7.f323255j, sVar7.f323256k, this.f323207m, this.f323208n);
            this.f323209o.f323246a.setMute(true);
            s sVar8 = this.f323209o;
            sVar8.f323246a.k(sVar8.f323250e);
            s sVar9 = this.f323209o;
            sVar9.f323246a.u(sVar9.f323262q);
            s sVar10 = this.f323209o;
            sVar10.f323249d = q.INITIALIZED;
            sVar10.j("MicroMsg.FaceVideoRecorder", "hy: init in main thread cost %d ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }
}

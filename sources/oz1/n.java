package oz1;

import com.tencent.mm.plugin.facedetect.model.v;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f323229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f323231f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f323232g;

    public n(s sVar, r rVar, String str, String str2) {
        this.f323232g = sVar;
        this.f323229d = rVar;
        this.f323230e = str;
        this.f323231f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f323232g.f323247b) {
            s sVar = this.f323232g;
            sVar.f323254i = this.f323229d;
            q qVar = sVar.f323249d;
            if (qVar == q.UNINITIALIZED) {
                sVar.i("MicroMsg.FaceVideoRecorder", "hy: not initialized. should not happen", new Object[0]);
                s.c(this.f323232g);
                r rVar = this.f323232g.f323254i;
                if (rVar != null) {
                    rVar.a(null);
                    this.f323232g.f323254i = null;
                }
                return;
            }
            if (qVar != q.CANCELLED && qVar != q.INITIALIZED) {
                if (qVar == q.STOPPED) {
                    sVar.j("MicroMsg.FaceVideoRecorder", "hy: already stopped", new Object[0]);
                    r rVar2 = this.f323232g.f323254i;
                    if (rVar2 != null) {
                        rVar2.a(this.f323230e);
                        this.f323232g.f323254i = null;
                    }
                    return;
                }
                q qVar2 = q.STOPPING;
                if (qVar == qVar2) {
                    sVar.j("MicroMsg.FaceVideoRecorder", "hy: stopping. wait", new Object[0]);
                    return;
                }
                sVar.j("MicroMsg.FaceVideoRecorder", "hy: stop record and release" + Thread.currentThread().getName(), new Object[0]);
                v.b().d(this.f323232g.f323261p);
                s sVar2 = this.f323232g;
                sVar2.f323249d = qVar2;
                sVar2.f323246a.g(new m(this));
                return;
            }
            m2.s("MicroMsg.FaceVideoRecorder", "hy: cancelled or not started capturing.", null);
            s.c(this.f323232g);
            r rVar3 = this.f323232g.f323254i;
            if (rVar3 != null) {
                rVar3.a(null);
                this.f323232g.f323254i = null;
            }
        }
    }
}

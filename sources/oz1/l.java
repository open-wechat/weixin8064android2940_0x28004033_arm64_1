package oz1;

import com.tencent.mm.plugin.facedetect.model.v;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f323227d;

    public l(s sVar) {
        this.f323227d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f323227d.f323247b) {
            s sVar = this.f323227d;
            if (sVar.f323249d == q.UNINITIALIZED) {
                sVar.i("MicroMsg.FaceVideoRecorder", "hy: not started when cancel. should not happen", new Object[0]);
                s.c(this.f323227d);
                return;
            }
            sVar.j("MicroMsg.FaceVideoRecorder", "hy: cancel record", new Object[0]);
            this.f323227d.f323246a.cancel();
            s.c(this.f323227d);
            v.b().d(this.f323227d.f323261p);
            s sVar2 = this.f323227d;
            sVar2.f323249d = q.CANCELLED;
            sVar2.f323259n.d();
        }
    }
}

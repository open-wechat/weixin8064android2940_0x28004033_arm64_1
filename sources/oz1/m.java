package oz1;

import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f323228d;

    public m(n nVar) {
        this.f323228d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = s.f323243r;
        this.f323228d.f323232g.j("MicroMsg.FaceVideoRecorder", "mediaRecorder stop success", new Object[0]);
        synchronized (this.f323228d.f323232g.f323247b) {
            this.f323228d.f323232g.j("MicroMsg.FaceVideoRecorder", "carson: begin to stop" + this.f323228d.f323230e, new Object[0]);
            n nVar = this.f323228d;
            nVar.f323232g.f323249d = q.STOPPED;
            w6.h(nVar.f323231f);
            n nVar2 = this.f323228d;
            r rVar = nVar2.f323232g.f323254i;
            if (rVar != null) {
                rVar.a(nVar2.f323230e);
                this.f323228d.f323232g.f323254i = null;
            }
        }
    }
}

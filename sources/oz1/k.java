package oz1;

import com.tencent.mm.plugin.facedetect.model.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes13.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f323226d;

    public k(s sVar) {
        this.f323226d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f323226d.f323247b) {
            s sVar = this.f323226d;
            q qVar = sVar.f323249d;
            if (qVar == q.UNINITIALIZED) {
                sVar.i("MicroMsg.FaceVideoRecorder", "hy: not started. should not happen", new Object[0]);
                s.c(this.f323226d);
                return;
            }
            q qVar2 = q.STARTED;
            if (qVar == qVar2) {
                m2.s("MicroMsg.FaceVideoRecorder", "hy: already started or wait start", null);
                return;
            }
            sVar.j("MicroMsg.FaceVideoRecorder", "hy: startRecord record", new Object[0]);
            v vVarB = v.b();
            vVarB.getClass();
            synchronized (v.f94503c) {
                List list = vVarB.f94504a;
                if (list != null) {
                    list.clear();
                }
            }
            v.b().a(this.f323226d.f323261p);
            s sVar2 = this.f323226d;
            sVar2.f323246a.y(sVar2.f323250e, sVar2.f323251f, sVar2.f323252g);
            this.f323226d.f323249d = qVar2;
        }
    }
}

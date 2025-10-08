package uv0;

import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import rg0.j1;

/* loaded from: classes8.dex */
public class j implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f376221d;

    public j(o oVar) {
        this.f376221d = oVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        if (j1.d().f66676n) {
            m2.s("MicroMsg.SpeexUploadCore", "skiped resume speex uploader, not foreground", null);
            return false;
        }
        m6 m6Var = this.f376221d.f376227a;
        synchronized (m6Var.f182345f) {
            m6Var.f182341b = false;
            synchronized (m6Var.f182345f) {
                m6Var.f182345f.notifyAll();
            }
        }
        return false;
    }
}

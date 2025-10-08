package uv0;

import android.os.MessageQueue;

/* loaded from: classes8.dex */
public class l implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f376223d;

    public l(m mVar) {
        this.f376223d = mVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        o oVar = this.f376223d.f376224d;
        oVar.f376227a.a(new k(this));
        return false;
    }
}

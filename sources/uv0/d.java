package uv0;

import android.os.MessageQueue;

/* loaded from: classes8.dex */
public class d implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f376199d;

    public d(e eVar) {
        this.f376199d = eVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        o oVarB = o.b();
        oVarB.f376227a.a(this.f376199d.f376200d);
        return false;
    }
}

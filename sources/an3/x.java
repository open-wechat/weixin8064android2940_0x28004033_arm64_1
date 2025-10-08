package an3;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes6.dex */
public final class x implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f4720d;

    public x(di5.a aVar) {
        this.f4720d = aVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        this.f4720d.invoke();
        return false;
    }
}

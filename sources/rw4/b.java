package rw4;

import android.os.MessageQueue;

/* loaded from: classes9.dex */
public class b implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ g f350367d;

    public b(g gVar) {
        this.f350367d = gVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        while (true) {
            g gVar = this.f350367d;
            if (gVar.f350373c.size() <= 0) {
                return true;
            }
            gVar.f350375e.a((String) gVar.f350373c.removeFirst());
        }
    }
}

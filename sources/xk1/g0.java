package xk1;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes6.dex */
public final class g0 implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f424375d;

    public g0(int i16) {
        this.f424375d = i16;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        int i16 = this.f424375d;
        if (i16 == -1) {
            uk1.l lVar = uk1.l.f373586a;
            for (Integer num : (Integer[]) ((oh5.n) uk1.l.f373589d).getValue()) {
                i0.a(i0.f424380a, num.intValue());
            }
        } else {
            i0.a(i0.f424380a, i16);
        }
        return false;
    }
}

package r11;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes8.dex */
public class i implements MessageQueue.IdleHandler {
    public i(j jVar) {
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myLooper().quit();
        return false;
    }
}

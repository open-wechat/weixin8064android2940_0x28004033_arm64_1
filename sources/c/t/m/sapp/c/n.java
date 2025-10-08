package c.t.m.sapp.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes9.dex */
public class n {
    public static boolean a(Handler handler) {
        return a(handler == null ? null : handler.getLooper());
    }

    public static boolean a(Looper looper) {
        return looper != null && looper.getThread().isAlive();
    }

    public static boolean a(Handler handler, int i16, long j16) {
        return a(handler, handler == null ? null : handler.obtainMessage(i16), j16);
    }

    public static boolean a(Handler handler, Message message, long j16) {
        if (message == null || !a(handler)) {
            return false;
        }
        return handler.sendMessageDelayed(message, j16);
    }
}

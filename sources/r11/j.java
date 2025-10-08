package r11;

import android.os.Looper;

/* loaded from: classes8.dex */
public class j implements Runnable {
    public j(f0 f0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.myQueue().addIdleHandler(new i(this));
    }
}

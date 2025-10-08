package ce5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
public class n extends Handler {
    public n(p pVar, Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        if (message.getCallback() != null && (message.getCallback() instanceof de5.l) && ((de5.l) message.getCallback()).isCancelled()) {
            return;
        }
        super.dispatchMessage(message);
    }
}

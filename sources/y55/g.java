package y55;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes4.dex */
public class g extends Handler {
    public g(h hVar, Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        f fVar = (f) message.obj;
        int i16 = message.what;
        if (i16 == 1) {
            fVar.getClass();
            fVar.d();
            synchronized (fVar.f430111g) {
                fVar.f430114m = true;
                fVar.f430111g.notify();
            }
            return;
        }
        if (i16 == 2) {
            fVar.getClass();
        } else if (i16 == 3) {
            fVar.getClass();
        } else {
            if (i16 != 4) {
                return;
            }
            fVar.e();
        }
    }
}

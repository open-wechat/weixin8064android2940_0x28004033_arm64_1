package androidx.loader.content;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class j extends Handler {
    public j() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        CountDownLatch countDownLatch;
        i iVar = (i) message.obj;
        int i16 = message.what;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            iVar.f7354a.getClass();
            return;
        }
        m mVar = iVar.f7354a;
        Object obj = iVar.f7355b[0];
        if (mVar.f7366g.get()) {
            a aVar = (a) mVar;
            countDownLatch = aVar.f7348n;
            try {
                aVar.f7350p.dispatchOnCancelled(aVar, obj);
                countDownLatch.countDown();
            } finally {
            }
        } else {
            a aVar2 = (a) mVar;
            countDownLatch = aVar2.f7348n;
            try {
                aVar2.f7350p.dispatchOnLoadComplete(aVar2, obj);
            } finally {
            }
        }
        mVar.f7365f = k.FINISHED;
    }
}

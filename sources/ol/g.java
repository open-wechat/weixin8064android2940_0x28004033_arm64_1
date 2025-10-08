package ol;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes11.dex */
public final class g extends Handler {

    /* renamed from: a */
    public final /* synthetic */ i f320402a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(Looper.getMainLooper());
        this.f320402a = iVar;
    }

    public void a() {
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] PendingActionScheduler.schedulePendingActions called.", null);
        sendMessageAtFrontOfQueue(Message.obtain(this.f320402a.f320407b, 2));
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 1) {
            m2.s("MicroMsg.FirstScreenArrangement2", "[!] Watchdog barked.", null);
            removeMessages(1);
            removeMessages(2);
            sendEmptyMessage(2);
            return;
        }
        if (i16 != 2) {
            return;
        }
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] Pending actions scheduled.", null);
        removeMessages(1);
        removeMessages(2);
        synchronized (this.f320402a.f320409d) {
            if (this.f320402a.f320411f) {
                return;
            }
            this.f320402a.f320411f = true;
            ((t0) t0.f344539d).g(new f(this));
        }
    }
}

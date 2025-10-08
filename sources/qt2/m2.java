package qt2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes10.dex */
public class m2 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s2 f339929a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(s2 s2Var, Looper looper) {
        super(looper);
        this.f339929a = s2Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (message.what == 1) {
            r2 r2Var = (r2) message.obj;
            Handler handler = this.f339929a.f340025x;
            handler.sendMessageDelayed(handler.obtainMessage(1, r2Var), 500L);
        }
    }
}

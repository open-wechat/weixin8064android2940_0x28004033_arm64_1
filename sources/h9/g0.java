package h9;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes15.dex */
public final class g0 extends Handler implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final f0 f259971d;

    public g0(f0 f0Var) {
        this.f259971d = f0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f259971d.g();
    }

    @Override // java.lang.Runnable
    public void run() {
        sendEmptyMessage(0);
    }
}

package ee5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes11.dex */
public class e extends Handler {

    /* renamed from: a */
    public final /* synthetic */ o f220772a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, Looper looper) {
        super(looper);
        this.f220772a = oVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        this.f220772a.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.f220772a.b(message);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j16) {
        o oVar = this.f220772a;
        message.setTarget(oVar.f220800f);
        return oVar.sendMessageAtTime(message, j16);
    }

    @Override // android.os.Handler
    public String toString() {
        return this.f220772a.toString();
    }
}

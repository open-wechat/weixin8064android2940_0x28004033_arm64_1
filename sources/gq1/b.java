package gq1;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b extends Handler {

    /* renamed from: a */
    public final /* synthetic */ Handler f255355a;

    public b(c cVar, Handler handler) {
        this.f255355a = handler;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            m2.j("MicroMsg.INotificationManagerInvocationHandler", "run on my handler", null);
            this.f255355a.handleMessage(message);
        } catch (Exception unused) {
            m2.j("MicroMsg.INotificationManagerInvocationHandler", "protect succ", null);
        }
    }
}

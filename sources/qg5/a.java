package qg5;

import android.os.MessageQueue;

/* loaded from: classes11.dex */
public class a implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ b f336932d;

    public a(b bVar) {
        this.f336932d = bVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        bf5.c.b(this.f336932d.f435259a).e();
        return false;
    }
}

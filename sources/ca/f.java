package ca;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes12.dex */
public class f implements Handler.Callback {

    /* renamed from: d */
    public final /* synthetic */ g f21108d;

    public f(g gVar) {
        this.f21108d = gVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        g gVar = this.f21108d;
        s.e.a(message.obj);
        synchronized (gVar.f21110a) {
            throw null;
        }
    }
}

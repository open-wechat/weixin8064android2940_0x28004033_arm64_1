package fk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.eclipsesource.mmv8.V8ScriptException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class y extends Handler {

    /* renamed from: a */
    public final /* synthetic */ z f230172a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, Looper looper) {
        super(looper);
        this.f230172a = zVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        try {
            super.dispatchMessage(message);
        } catch (V8ScriptException e16) {
            q qVar = this.f230172a.f230179a;
            if (qVar != null) {
                a aVar = ((f) qVar).f229973a.f229965e;
                AtomicInteger atomicInteger = a.f229913x;
                aVar.f(e16);
            }
        }
        if (this.f230172a.f230182d.f230055a) {
            ((LinkedBlockingDeque) this.f230172a.f230182d.f230056b).pollFirst();
        }
    }
}

package ee5;

import android.os.Handler;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.Future;

/* loaded from: classes11.dex */
public class n implements de5.j, de5.d {

    /* renamed from: d */
    public Future f220790d;

    /* renamed from: e */
    public final Message f220791e;

    /* renamed from: f */
    public final String f220792f;

    /* renamed from: g */
    public final Object f220793g;

    /* renamed from: h */
    public final /* synthetic */ o f220794h;

    public n(o oVar, Message message) {
        this.f220794h = oVar;
        if (message == null) {
            throw new NullPointerException("msg is null");
        }
        this.f220791e = message;
        this.f220792f = oVar.f220798d + "#" + oVar.getMessageName(message);
        this.f220793g = oVar;
    }

    @Override // de5.f
    public boolean a() {
        return this.f220794h.f220796b;
    }

    public boolean b() {
        o oVar = this.f220794h;
        Message message = this.f220791e;
        oVar.getClass();
        if (message != null) {
            try {
                ge5.b bVar = oVar.f220801g;
                Object[] objArr = new Object[0];
                synchronized (bVar) {
                    bVar.a(message, false, objArr);
                }
            } catch (Exception e16) {
                throw new RuntimeException(e16);
            }
        }
        return this.f220790d.cancel(false);
    }

    @Override // de5.d
    public void f(Future future) {
        this.f220790d = future;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return this.f220792f;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f220794h;
        boolean z16 = oVar.f220797c.get();
        String str = this.f220792f;
        if (z16) {
            this.f220790d.cancel(false);
            rd5.o.f344523c.w("SerialHandler", String.format("this handler has quit! %s", str), new Object[0]);
            return;
        }
        Message message = this.f220791e;
        if (message.getTarget() == null && message.obj == null && message.what == 0) {
            this.f220790d.cancel(false);
            rd5.o.f344523c.w("SerialHandler", String.format("maybe it's removed before! %s", str), new Object[0]);
            return;
        }
        Handler target = message.getTarget();
        Objects.requireNonNull(target, "target is null!");
        target.dispatchMessage(message);
        try {
            ge5.b bVar = oVar.f220801g;
            Object[] objArr = new Object[0];
            synchronized (bVar) {
                bVar.a(message, false, objArr);
            }
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }
}

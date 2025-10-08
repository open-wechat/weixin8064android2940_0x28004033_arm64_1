package ee5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Printer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import rd5.t0;

/* loaded from: classes11.dex */
public class o implements xd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final Handler.Callback f220795a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f220796b = true;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f220797c = new AtomicBoolean();

    /* renamed from: d, reason: collision with root package name */
    public final String f220798d;

    /* renamed from: e, reason: collision with root package name */
    public final b f220799e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f220800f;

    /* renamed from: g, reason: collision with root package name */
    public final ge5.b f220801g;

    public o(b bVar, Handler.Callback callback) {
        e eVar = new e(this, Looper.getMainLooper());
        this.f220800f = eVar;
        this.f220801g = new ge5.b(Message.class, "recycleUnchecked", new Class[0]);
        Objects.requireNonNull(bVar);
        this.f220799e = bVar;
        this.f220798d = bVar.f220770a;
        this.f220795a = callback;
        try {
            ge5.a aVar = new ge5.a(Handler.class, "mLooper");
            synchronized (aVar) {
                aVar.c(eVar, null, false);
            }
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    public n a(Message message) {
        return new n(this, message);
    }

    public void b(Message message) {
    }

    @Override // xd5.a
    public void dispatchMessage(Message message) {
        if (message.getCallback() != null) {
            message.getCallback().run();
            return;
        }
        Handler.Callback callback = this.f220795a;
        if (callback == null || !callback.handleMessage(message)) {
            b(message);
        }
    }

    @Override // xd5.a
    public void dump(Printer printer, String str) {
        printer.println(str + this.f220799e.f220771b.c().toString());
    }

    @Override // xd5.a
    public boolean executeOrSendMessage(Message message) {
        if (b.d() != this.f220799e) {
            return sendMessage(message);
        }
        dispatchMessage(message);
        return true;
    }

    @Override // xd5.a
    public Looper getLooper() {
        return null;
    }

    @Override // xd5.a
    public String getMessageName(Message message) {
        return this.f220800f.getMessageName(message);
    }

    @Override // xd5.a
    public Handler getSelf() {
        return null;
    }

    @Override // xd5.a
    public b getSerial() {
        return this.f220799e;
    }

    @Override // xd5.a
    public String getSerialTag() {
        return this.f220798d;
    }

    @Override // xd5.a
    public boolean hasMessages(int i16) {
        return this.f220799e.f220771b.b(new k(this, i16));
    }

    @Override // xd5.a
    public boolean isQuit() {
        return this.f220797c.get();
    }

    @Override // xd5.a
    public Message obtainMessage() {
        return this.f220800f.obtainMessage();
    }

    @Override // xd5.a
    public boolean post(Runnable runnable) {
        return this.f220800f.post(runnable);
    }

    @Override // xd5.a
    public boolean postAtFrontOfQueue(Runnable runnable) {
        Handler handler = this.f220800f;
        return handler.sendMessageAtTime(Message.obtain(handler, runnable), Long.MIN_VALUE);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, long j16) {
        return this.f220800f.postAtTime(runnable, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, long j16) {
        return this.f220800f.postDelayed(runnable, j16);
    }

    @Override // xd5.a
    public boolean quit() {
        if (!this.f220797c.compareAndSet(false, true)) {
            return false;
        }
        this.f220799e.f220771b.h(new m(this));
        return true;
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable) {
        this.f220799e.f220771b.h(new f(this, runnable));
    }

    @Override // xd5.a
    public void removeCallbacksAndMessages(Object obj) {
        this.f220799e.f220771b.h(new j(this, obj));
    }

    @Override // xd5.a
    public void removeMessages(int i16) {
        this.f220799e.f220771b.h(new h(this, i16));
    }

    @Override // xd5.a
    public boolean sendEmptyMessage(int i16) {
        return this.f220800f.sendEmptyMessage(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageAtTime(int i16, long j16) {
        return this.f220800f.sendEmptyMessageAtTime(i16, j16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageDelayed(int i16, long j16) {
        return this.f220800f.sendEmptyMessageDelayed(i16, j16);
    }

    @Override // xd5.a
    public boolean sendMessage(Message message) {
        return this.f220800f.sendMessage(message);
    }

    @Override // xd5.a
    public boolean sendMessageAtFrontOfQueue(Message message) {
        return this.f220800f.sendMessageAtTime(message, Long.MIN_VALUE);
    }

    @Override // xd5.a
    public boolean sendMessageAtTime(Message message, long j16) {
        n nVarA = a(message);
        if (isQuit()) {
            rd5.o.f344521a.b(nVarA.f220792f, 0, this.f220798d, true);
            return false;
        }
        if (((t0) t0.f344539d).f344541a.get()) {
            rd5.o.f344521a.b(nVarA.f220792f, 0, this.f220798d, true);
            return false;
        }
        if (j16 != Long.MIN_VALUE) {
            long jUptimeMillis = j16 - SystemClock.uptimeMillis();
            if (b.b() == this.f220799e) {
                ((t0) t0.f344539d).E(nVarA, jUptimeMillis);
            } else {
                ((t0) t0.f344539d).k(nVarA, jUptimeMillis, this.f220798d);
            }
        } else if (b.b() == this.f220799e) {
            ((t0) t0.f344539d).D(nVarA);
        } else {
            ((t0) t0.f344539d).i(nVarA, this.f220798d);
        }
        return true;
    }

    @Override // xd5.a
    public boolean sendMessageDelayed(Message message, long j16) {
        return this.f220800f.sendMessageDelayed(message, j16);
    }

    public String toString() {
        return String.format("SerialHandler(%s) %s", this.f220798d, getClass().getName());
    }

    @Override // xd5.a
    public Message obtainMessage(int i16) {
        return this.f220800f.obtainMessage(i16);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, Object obj, long j16) {
        return this.f220800f.postAtTime(runnable, obj, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, Object obj, long j16) {
        Message messageObtain = Message.obtain(this.f220800f, runnable);
        messageObtain.obj = obj;
        return sendMessageDelayed(messageObtain, j16);
    }

    @Override // xd5.a
    public boolean hasMessages(int i16, Object obj) {
        return this.f220799e.f220771b.b(new l(this, obj));
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, Object obj) {
        return this.f220800f.obtainMessage(i16, obj);
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable, Object obj) {
        this.f220799e.f220771b.h(new g(this, runnable, obj));
    }

    @Override // xd5.a
    public void removeMessages(int i16, Object obj) {
        this.f220799e.f220771b.h(new i(this, i16, obj));
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18) {
        return this.f220800f.obtainMessage(i16, i17, i18);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18, Object obj) {
        return this.f220800f.obtainMessage(i16, i17, i18, obj);
    }
}

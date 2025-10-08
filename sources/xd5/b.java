package xd5;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Printer;
import java.util.concurrent.atomic.AtomicBoolean;
import rd5.o;

/* loaded from: classes11.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f422832a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f422833b = new AtomicBoolean();

    public b(Handler handler) {
        this.f422832a = handler;
    }

    @Override // xd5.a
    public void dispatchMessage(Message message) {
        this.f422832a.dispatchMessage(message);
    }

    @Override // xd5.a
    public void dump(Printer printer, String str) {
        this.f422832a.dump(printer, str);
    }

    @Override // xd5.a
    public boolean executeOrSendMessage(Message message) {
        if (isQuit()) {
            return false;
        }
        if (getLooper() != Looper.myLooper()) {
            return sendMessage(message);
        }
        this.f422832a.dispatchMessage(message);
        return true;
    }

    @Override // xd5.a
    public Looper getLooper() {
        return this.f422832a.getLooper();
    }

    @Override // xd5.a
    public String getMessageName(Message message) {
        return this.f422832a.getMessageName(message);
    }

    @Override // xd5.a
    public Handler getSelf() {
        return this.f422832a;
    }

    @Override // xd5.a
    public ee5.b getSerial() {
        return null;
    }

    @Override // xd5.a
    public String getSerialTag() {
        return null;
    }

    @Override // xd5.a
    public boolean hasMessages(int i16) {
        return this.f422832a.hasMessages(i16);
    }

    @Override // xd5.a
    public boolean isQuit() {
        return this.f422833b.get();
    }

    @Override // xd5.a
    public Message obtainMessage() {
        return this.f422832a.obtainMessage();
    }

    @Override // xd5.a
    public boolean post(Runnable runnable) {
        return this.f422832a.post(runnable);
    }

    @Override // xd5.a
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.f422832a.postAtFrontOfQueue(runnable);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, long j16) {
        return this.f422832a.postAtTime(runnable, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, long j16) {
        return this.f422832a.postDelayed(runnable, j16);
    }

    @Override // xd5.a
    public boolean quit() {
        if (!this.f422833b.compareAndSet(false, true)) {
            return false;
        }
        removeCallbacksAndMessages(null);
        if (getLooper() != null) {
            o.f344523c.w("WrapperHandler", "Do you want to quit this looper thread? You'd better get this Looper to quit.", new Object[0]);
        }
        return true;
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable) {
        this.f422832a.removeCallbacks(runnable);
    }

    @Override // xd5.a
    public void removeCallbacksAndMessages(Object obj) {
        this.f422832a.removeCallbacksAndMessages(obj);
    }

    @Override // xd5.a
    public void removeMessages(int i16) {
        this.f422832a.removeMessages(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessage(int i16) {
        return this.f422832a.sendEmptyMessage(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageAtTime(int i16, long j16) {
        return this.f422832a.sendEmptyMessageAtTime(i16, j16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageDelayed(int i16, long j16) {
        return this.f422832a.sendEmptyMessageDelayed(i16, j16);
    }

    @Override // xd5.a
    public boolean sendMessage(Message message) {
        return this.f422832a.sendMessage(message);
    }

    @Override // xd5.a
    public boolean sendMessageAtFrontOfQueue(Message message) {
        return this.f422832a.sendMessageAtFrontOfQueue(message);
    }

    @Override // xd5.a
    public boolean sendMessageAtTime(Message message, long j16) {
        if (isQuit()) {
            return false;
        }
        return this.f422832a.sendMessageAtTime(message, j16);
    }

    @Override // xd5.a
    public boolean sendMessageDelayed(Message message, long j16) {
        return this.f422832a.sendMessageDelayed(message, j16);
    }

    public String toString() {
        return this.f422832a.toString();
    }

    @Override // xd5.a
    public boolean hasMessages(int i16, Object obj) {
        return this.f422832a.hasMessages(i16, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16) {
        return this.f422832a.obtainMessage(i16);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, Object obj, long j16) {
        return this.f422832a.postAtTime(runnable, obj, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, Object obj, long j16) {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f422832a.postDelayed(runnable, obj, j16);
        }
        throw new RuntimeException("Call requires API level 28 (current min is 19): android.os.Handler#postDelayed");
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable, Object obj) {
        this.f422832a.removeCallbacks(runnable, obj);
    }

    @Override // xd5.a
    public void removeMessages(int i16, Object obj) {
        this.f422832a.removeMessages(i16, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, Object obj) {
        return this.f422832a.obtainMessage(i16, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18) {
        return this.f422832a.obtainMessage(i16, i17, i18);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18, Object obj) {
        return this.f422832a.obtainMessage(i16, i17, i18, obj);
    }
}

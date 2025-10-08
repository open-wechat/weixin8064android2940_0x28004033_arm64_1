package com.tencent.mm.sdk.platformtools;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Printer;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class q3 implements xd5.a {
    private static final long SLOW_DURATION = 5000;
    private static final long SLOW_UI_DURATION = 300;
    private static final Handler UIHandler = new Handler(Looper.getMainLooper());
    private final Object lock;
    private o3 mTaskWatch;
    private final xd5.a realHandler;
    private volatile Message runningMsg;

    public q3() {
        this.lock = new Object();
        this.realHandler = a(Looper.myLooper(), ee5.b.d(), null);
    }

    public static Handler createFreeHandler(Looper looper) {
        return new Handler(looper);
    }

    public final xd5.a a(Looper looper, ee5.b bVar, n3 n3Var) {
        if (looper == Looper.getMainLooper() || bVar == ee5.b.b()) {
            return new xd5.b(new l3(this, Looper.getMainLooper(), n3Var, Looper.getMainLooper().getThread().getId(), n3Var));
        }
        if (bVar != null) {
            return new m3(this, bVar, n3Var, Looper.getMainLooper().getThread().getId(), n3Var);
        }
        if (looper != null) {
            return new xd5.b(new l3(this, looper, n3Var, Looper.getMainLooper().getThread().getId(), n3Var));
        }
        throw new RuntimeException("looper and serial is null!");
    }

    public void afterDispatchMessage(Message message) {
    }

    public void beforeDispatchMessage(Message message) {
    }

    public void beforeSendMessage(Message message, long j16) {
    }

    @Override // xd5.a
    public final void dispatchMessage(Message message) {
        this.realHandler.dispatchMessage(message);
    }

    @Override // xd5.a
    public void dump(Printer printer, String str) {
        this.realHandler.dump(printer, str);
    }

    @Override // xd5.a
    public boolean executeOrSendMessage(Message message) {
        return this.realHandler.executeOrSendMessage(message);
    }

    @Override // xd5.a
    public Looper getLooper() {
        return this.realHandler.getLooper();
    }

    @Override // xd5.a
    public String getMessageName(Message message) {
        return this.realHandler.getMessageName(message);
    }

    public Message getRunningMessage() {
        return this.runningMsg;
    }

    @Override // xd5.a
    public final Handler getSelf() {
        return this.realHandler.getSelf();
    }

    @Override // xd5.a
    public ee5.b getSerial() {
        return this.realHandler.getSerial();
    }

    @Override // xd5.a
    public String getSerialTag() {
        return this.realHandler.getSerialTag();
    }

    public void handleMessage(Message message) {
    }

    @Override // xd5.a
    public boolean hasMessages(int i16) {
        return this.realHandler.hasMessages(i16);
    }

    @Override // xd5.a
    public boolean isQuit() {
        return this.realHandler.isQuit();
    }

    public void join() {
        join(0L);
    }

    @Override // xd5.a
    public Message obtainMessage() {
        return this.realHandler.obtainMessage();
    }

    @Override // xd5.a
    public boolean post(Runnable runnable) {
        o3 o3Var = this.mTaskWatch;
        return o3Var != null ? this.realHandler.post(p3.a(runnable, o3Var)) : this.realHandler.post(runnable);
    }

    @Override // xd5.a
    public boolean postAtFrontOfQueue(Runnable runnable) {
        o3 o3Var = this.mTaskWatch;
        return o3Var != null ? this.realHandler.postAtFrontOfQueue(p3.a(runnable, o3Var)) : this.realHandler.postAtFrontOfQueue(runnable);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, long j16) {
        o3 o3Var = this.mTaskWatch;
        return o3Var != null ? this.realHandler.postAtTime(p3.a(runnable, o3Var), j16) : this.realHandler.postAtTime(runnable, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, long j16) {
        o3 o3Var = this.mTaskWatch;
        return o3Var != null ? this.realHandler.postDelayed(p3.a(runnable, o3Var), j16) : this.realHandler.postDelayed(runnable, j16);
    }

    @Deprecated
    public final boolean postToWorker(Runnable runnable) {
        return this.realHandler.post(runnable);
    }

    public void postUI(Runnable runnable) {
        UIHandler.post(runnable);
    }

    public void postUIDelayed(Runnable runnable, long j16) {
        UIHandler.postDelayed(runnable, j16);
    }

    @Override // xd5.a
    public boolean quit() {
        boolean zQuit;
        synchronized (this.lock) {
            zQuit = this.realHandler.quit();
            this.lock.notifyAll();
        }
        return zQuit;
    }

    public boolean quitSafely() {
        this.realHandler.post(new k3(this));
        return true;
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable) {
        if (this.mTaskWatch != null) {
            this.realHandler.removeCallbacks((p3) ((ConcurrentHashMap) p3.f182419f).remove(runnable));
        } else {
            this.realHandler.removeCallbacks(runnable);
        }
    }

    @Override // xd5.a
    public void removeCallbacksAndMessages(Object obj) {
        this.realHandler.removeCallbacksAndMessages(obj);
    }

    @Override // xd5.a
    public void removeMessages(int i16) {
        this.realHandler.removeMessages(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessage(int i16) {
        return this.realHandler.sendEmptyMessage(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageAtTime(int i16, long j16) {
        return this.realHandler.sendEmptyMessageAtTime(i16, j16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageDelayed(int i16, long j16) {
        return this.realHandler.sendEmptyMessageDelayed(i16, j16);
    }

    @Override // xd5.a
    public boolean sendMessage(Message message) {
        return this.realHandler.sendMessage(message);
    }

    @Override // xd5.a
    public boolean sendMessageAtFrontOfQueue(Message message) {
        return this.realHandler.sendMessageAtFrontOfQueue(message);
    }

    @Override // xd5.a
    public final boolean sendMessageAtTime(Message message, long j16) {
        return this.realHandler.sendMessageAtTime(message, j16);
    }

    @Override // xd5.a
    public boolean sendMessageDelayed(Message message, long j16) {
        return this.realHandler.sendMessageDelayed(message, j16);
    }

    public void setHasDefaultLooper(boolean z16) {
        xd5.a aVar = this.realHandler;
        if (aVar instanceof ee5.o) {
            ((ee5.o) aVar).getClass();
        }
    }

    public void setLogging(boolean z16) {
        xd5.a aVar = this.realHandler;
        if (aVar instanceof ee5.o) {
            ((ee5.o) aVar).f220796b = z16;
        }
    }

    public void setTaskWatch(o3 o3Var) {
        this.mTaskWatch = o3Var;
    }

    public String toString() {
        return this.realHandler.toString();
    }

    @Override // xd5.a
    public boolean hasMessages(int i16, Object obj) {
        return this.realHandler.hasMessages(i16, obj);
    }

    public void join(long j16) {
        synchronized (this.lock) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j16 < 0) {
                throw new IllegalArgumentException("timeout value is negative");
            }
            if (j16 == 0) {
                while (!isQuit()) {
                    this.lock.wait(j16);
                }
            } else {
                long jCurrentTimeMillis2 = 0;
                while (!isQuit()) {
                    long j17 = j16 - jCurrentTimeMillis2;
                    if (j17 <= 0) {
                        break;
                    }
                    this.lock.wait(j17);
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                }
            }
        }
    }

    @Override // xd5.a
    public Message obtainMessage(int i16) {
        return this.realHandler.obtainMessage(i16);
    }

    @Override // xd5.a
    public void removeMessages(int i16, Object obj) {
        this.realHandler.removeMessages(i16, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, Object obj) {
        return this.realHandler.obtainMessage(i16, obj);
    }

    public q3(n3 n3Var) {
        this.lock = new Object();
        this.realHandler = a(Looper.myLooper(), ee5.b.d(), n3Var);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18) {
        return this.realHandler.obtainMessage(i16, i17, i18);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, Object obj, long j16) {
        o3 o3Var = this.mTaskWatch;
        if (o3Var != null) {
            return this.realHandler.postAtTime(p3.a(runnable, o3Var), obj, j16);
        }
        return this.realHandler.postAtTime(runnable, obj, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, Object obj, long j16) {
        o3 o3Var = this.mTaskWatch;
        if (o3Var != null) {
            return this.realHandler.postDelayed(p3.a(runnable, o3Var), obj, j16);
        }
        return this.realHandler.postDelayed(runnable, obj, j16);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18, Object obj) {
        return this.realHandler.obtainMessage(i16, i17, i18, obj);
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable, Object obj) {
        if (this.mTaskWatch != null) {
            this.realHandler.removeCallbacks((p3) ((ConcurrentHashMap) p3.f182419f).remove(runnable), obj);
        } else {
            this.realHandler.removeCallbacks(runnable, obj);
        }
    }

    public q3(Looper looper) {
        this.lock = new Object();
        Objects.requireNonNull(looper);
        this.realHandler = a(looper, null, null);
    }

    public q3(Looper looper, n3 n3Var) {
        this.lock = new Object();
        Objects.requireNonNull(looper);
        this.realHandler = a(looper, null, n3Var);
    }

    public q3(String str, n3 n3Var) {
        this.lock = new Object();
        Objects.requireNonNull(str);
        this.realHandler = a(null, ee5.b.a(str), n3Var);
    }

    public q3(String str) {
        this.lock = new Object();
        this.realHandler = a(null, ee5.b.a(str), null);
    }

    public q3(ee5.b bVar) {
        this.lock = new Object();
        Objects.requireNonNull(bVar);
        this.realHandler = a(null, bVar, null);
    }

    public q3(ee5.b bVar, n3 n3Var) {
        this.lock = new Object();
        Objects.requireNonNull(bVar);
        this.realHandler = a(null, bVar, n3Var);
    }
}

package com.tencent.mm.sdk.platformtools;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;

/* loaded from: classes11.dex */
public class x3 {

    /* renamed from: d */
    public static q3 f182587d;

    /* renamed from: a */
    public HandlerThread f182588a;

    /* renamed from: b */
    public q3 f182589b = null;

    /* renamed from: c */
    public String f182590c;

    public x3(HandlerThread handlerThread) {
        this.f182590c = null;
        this.f182588a = handlerThread;
        this.f182590c = handlerThread.getName();
    }

    public static q3 b() {
        if (f182587d == null) {
            f182587d = new q3(Looper.getMainLooper());
        }
        return f182587d;
    }

    public static boolean e() {
        return Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId();
    }

    public static void h(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        b().post(runnable);
    }

    public static void i(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        b().postDelayed(runnable, j16);
    }

    public static void l(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        b().removeCallbacks(runnable);
    }

    public static void m(int i16) throws SecurityException, IllegalArgumentException {
        try {
            Process.setThreadPriority(i16);
            m2.j("MicroMsg.MMHandlerThread", "setCurrentPriority to %d ok", Integer.valueOf(i16));
        } catch (Exception e16) {
            m2.j("MicroMsg.MMHandlerThread", "setCurrentPriority to %d fail, %s", Integer.valueOf(i16), e16.getMessage());
            m2.n("MicroMsg.MMHandlerThread", e16, "", new Object[0]);
        }
    }

    public Looper a() {
        return this.f182588a.getLooper();
    }

    public int c() {
        HandlerThread handlerThread = this.f182588a;
        if (handlerThread == null) {
            return -1;
        }
        return handlerThread.getThreadId();
    }

    public q3 d() {
        if (this.f182589b == null) {
            this.f182589b = new q3(this.f182588a.getLooper());
        }
        return this.f182589b;
    }

    public int f(Runnable runnable) {
        if (runnable == null) {
            return -1;
        }
        d().postAtFrontOfQueue(runnable);
        return 0;
    }

    public int g(v3 v3Var) {
        if (v3Var == null) {
            return -1;
        }
        return new q3(a()).postAtFrontOfQueue(new u3(this, v3Var)) ? 0 : -2;
    }

    public int j(Runnable runnable) {
        if (runnable == null) {
            return -1;
        }
        d().post(runnable);
        return 0;
    }

    public int k(Runnable runnable, long j16) {
        if (runnable == null) {
            return -1;
        }
        d().postDelayed(runnable, j16);
        return 0;
    }

    public void n() throws SecurityException, IllegalArgumentException {
        HandlerThread handlerThread = this.f182588a;
        if (handlerThread == null || !handlerThread.isAlive()) {
            m2.e("MicroMsg.MMHandlerThread", "setHighPriority failed thread is dead", null);
            return;
        }
        int threadId = this.f182588a.getThreadId();
        try {
            if (-8 == Process.getThreadPriority(threadId)) {
                m2.s("MicroMsg.MMHandlerThread", "setHighPriority No Need.", null);
            } else {
                Process.setThreadPriority(threadId, -8);
                m2.j("MicroMsg.MMHandlerThread", "thread:%d setHighPriority to %d", Integer.valueOf(threadId), Integer.valueOf(Process.getThreadPriority(threadId)));
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.MMHandlerThread", "thread:%d setHighPriority failed", Integer.valueOf(threadId));
            m2.n("MicroMsg.MMHandlerThread", e16, "", new Object[0]);
        }
    }

    public void o() throws SecurityException, IllegalArgumentException {
        HandlerThread handlerThread = this.f182588a;
        if (handlerThread == null || !handlerThread.isAlive()) {
            m2.e("MicroMsg.MMHandlerThread", "setLowPriority failed thread is dead", null);
            return;
        }
        int threadId = this.f182588a.getThreadId();
        try {
            if (Process.getThreadPriority(threadId) == 0) {
                m2.s("MicroMsg.MMHandlerThread", "setLowPriority No Need.", null);
            } else {
                Process.setThreadPriority(threadId, 0);
                m2.j("MicroMsg.MMHandlerThread", "thread:%d setLowPriority to %d", Integer.valueOf(threadId), Integer.valueOf(Process.getThreadPriority(threadId)));
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.MMHandlerThread", "thread:%d setLowPriority failed", Integer.valueOf(threadId));
            m2.n("MicroMsg.MMHandlerThread", e16, "", new Object[0]);
        }
    }

    public void p() throws SecurityException, IllegalArgumentException {
        HandlerThread handlerThread = this.f182588a;
        if (handlerThread == null || !handlerThread.isAlive()) {
            m2.e("MicroMsg.MMHandlerThread", "setLowestPriority failed thread is dead", null);
            return;
        }
        int threadId = this.f182588a.getThreadId();
        try {
            if (19 == Process.getThreadPriority(threadId)) {
                m2.s("MicroMsg.MMHandlerThread", "setLowestPriority No Need.", null);
            } else {
                Process.setThreadPriority(threadId, 19);
                m2.j("MicroMsg.MMHandlerThread", "thread:%d setLowestPriority to %d", Integer.valueOf(threadId), Integer.valueOf(Process.getThreadPriority(threadId)));
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.MMHandlerThread", "thread:%d setLowestPriority failed", Integer.valueOf(threadId));
            m2.n("MicroMsg.MMHandlerThread", e16, "", new Object[0]);
        }
    }
}

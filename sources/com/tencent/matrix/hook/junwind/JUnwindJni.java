package com.tencent.matrix.hook.junwind;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import gh.d;
import java.lang.ref.Reference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;
import vi.j;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u00c6\u0002\u0018\u00002\u00020\u0001J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0087 J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0011\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0087 J!\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0087 J\u001b\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000bH\u0087 J\u0019\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0087 J\u0011\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0087 J\u0019\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0087 J\t\u0010\u0016\u001a\u00020\u000bH\u0087 J\u0011\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0087 J#\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0087 J!\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0087 \u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/matrix/hook/junwind/JUnwindJni;", "", "", "bool", "Loh5/f0;", "nativeSetSuppressPtrDefer", "Ljava/lang/Thread;", "thread", "", "nativeGetThreadNativePeer", "nativePeer", "", "nativeGetTidOffsetFromArtThread", "offset", "tid", "nativeTestTidOffsetFromArtThread", "tidOffset", "nativeGetTidByOffsetOnceForThread", "nativeGetTidByOffsetOnceForNativePeer", "nativeGetPthreadOffsetFromArtThread", "pthreadOffset", "nativeTestPthreadOffsetFromArtThread", "nativeGetTidOffsetFromPthread", "nativeTestTidOffsetFromPthread", "nativeGetTidByOffsetTwiceForThread", "nativeGetTidByOffsetTwiceForNativePeer", "matrix-hooks_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes8.dex */
public final class JUnwindJni {

    /* renamed from: a */
    public static volatile boolean f34058a;

    /* renamed from: b */
    public static Field f34059b;

    /* renamed from: g */
    public static final JUnwindJni f34064g = new JUnwindJni();

    /* renamed from: c */
    public static final g f34060c = h.b(i.f319903d, d.f247101d);

    /* renamed from: d */
    public static int f34061d = -1;

    /* renamed from: e */
    public static int f34062e = -1;

    /* renamed from: f */
    public static int f34063f = -1;

    public static final int a(JUnwindJni jUnwindJni, Thread thread, int i16) {
        jUnwindJni.getClass();
        synchronized (((Map) f34060c.getValue())) {
            o.g(thread, "thread");
            if (kh.a.a(thread)) {
                long jD = d(thread);
                if (jD == 0) {
                    jD = nativeGetThreadNativePeer(thread);
                    j.f("Matrix.JUnwindJNI", "nativeGetThreadNativePeer, nativePeer=" + jD, new Object[0]);
                }
                if (jD != 0) {
                    return nativeGetTidByOffsetOnceForNativePeer(jD, i16);
                }
            }
            return -1;
        }
    }

    public static final String b() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f34058a);
        sb6.append('|');
        sb6.append(2);
        sb6.append('|');
        sb6.append(PthreadHackJni.f34066b);
        sb6.append(',');
        sb6.append(f34061d);
        sb6.append('|');
        sb6.append(f34062e);
        sb6.append('|');
        sb6.append(f34063f);
        return sb6.toString();
    }

    public static final Thread c(int i16, Set threads) {
        o.g(threads, "threads");
        int i17 = f34061d;
        Iterator it = threads.iterator();
        while (it.hasNext()) {
            Thread thread = (Thread) it.next();
            synchronized (((Map) f34060c.getValue())) {
                o.g(thread, "thread");
                if (kh.a.a(thread)) {
                    long jD = d(thread);
                    if (jD == 0) {
                        jD = nativeGetThreadNativePeer(thread);
                        j.f("Matrix.JUnwindJNI", "nativeGetThreadNativePeer, nativePeer=" + jD, new Object[0]);
                    }
                    if (jD != 0 && nativeGetTidByOffsetOnceForNativePeer(jD, i17) == i16) {
                        return thread;
                    }
                }
            }
        }
        return null;
    }

    public static final long d(Thread thread) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        o.g(thread, "thread");
        try {
            if (f34059b == null) {
                Field field = Thread.class.getDeclaredField("nativePeer");
                o.f(field, "field");
                field.setAccessible(true);
                f34059b = field;
            }
            Field field2 = f34059b;
            o.d(field2);
            Object obj = field2.get(thread);
            if (obj != null) {
                return ((Long) obj).longValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        } catch (Exception unused) {
            j.f("Matrix.JUnwindJNI", "getThreadNativePeerErr, thread=" + thread, new Object[0]);
            return 0L;
        }
    }

    public static boolean e(boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if (z16) {
            j.c("Matrix.JUnwindJNI", "status=" + b(), new Object[0]);
        }
        return f34058a && PthreadHackJni.d() && f34058a && f34061d > 0;
    }

    public static String f(int i16, Set set, boolean z16, String header, int i17, Object obj) {
        Thread thread;
        if ((i17 & 2) != 0) {
            set = null;
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        if ((i17 & 8) != 0) {
            header = "JUnwind";
        }
        o.g(header, "header");
        JUnwindJni jUnwindJni = f34064g;
        if (i16 == Process.myTid()) {
            thread = Thread.currentThread();
        } else if (i16 == Process.myPid()) {
            Looper mainLooper = Looper.getMainLooper();
            o.f(mainLooper, "Looper.getMainLooper()");
            thread = mainLooper.getThread();
        } else {
            Iterator it = (set == null ? Thread.getAllStackTraces().keySet() : set).iterator();
            while (true) {
                if (it.hasNext()) {
                    Thread thread2 = (Thread) it.next();
                    if ((thread2 instanceof HandlerThread) && ((HandlerThread) thread2).getThreadId() == i16) {
                        jUnwindJni.g(i16, thread2);
                        thread = thread2;
                        break;
                    }
                } else {
                    g gVar = f34060c;
                    synchronized (((Map) gVar.getValue())) {
                        Reference reference = (Reference) ((Map) gVar.getValue()).get(Integer.valueOf(i16));
                        thread = reference != null ? (Thread) reference.get() : null;
                    }
                }
            }
        }
        if (thread == null && e(false, 1, null)) {
            if (!z16) {
                try {
                    PthreadHackJni.e(true);
                } catch (Throwable th6) {
                    if (!z16) {
                        PthreadHackJni.e(false);
                    }
                    throw th6;
                }
            }
            if (set == null) {
                set = Thread.getAllStackTraces().keySet();
            }
            thread = c(i16, set);
            if (thread != null) {
                f34064g.g(i16, thread);
            }
            if (!z16) {
                PthreadHackJni.e(false);
            }
        }
        if (thread == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        StackTraceElement[] stackTrace = thread.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb6.append(sb6.length() == 0 ? "" : "\n");
            sb6.append("at ");
            sb6.append(stackTraceElement);
        }
        if (sb6.length() == 0) {
            return null;
        }
        return header.length() == 0 ? sb6.toString() : header + '\n' + ((Object) sb6);
    }

    public static final native int nativeGetPthreadOffsetFromArtThread(long nativePeer);

    public static final native long nativeGetThreadNativePeer(Thread thread);

    public static final native int nativeGetTidByOffsetOnceForNativePeer(long nativePeer, int tidOffset);

    public static final native int nativeGetTidByOffsetOnceForThread(Thread thread, int tidOffset);

    public static final native int nativeGetTidByOffsetTwiceForNativePeer(long nativePeer, int pthreadOffset, int tidOffset);

    public static final native int nativeGetTidByOffsetTwiceForThread(Thread thread, int pthreadOffset, int tidOffset);

    public static final native int nativeGetTidOffsetFromArtThread(long nativePeer);

    public static final native int nativeGetTidOffsetFromPthread();

    public static final native void nativeSetSuppressPtrDefer(boolean z16);

    public static final native int nativeTestPthreadOffsetFromArtThread(long nativePeer, int pthreadOffset);

    public static final native int nativeTestTidOffsetFromArtThread(long nativePeer, int offset, int tid);

    public static final native int nativeTestTidOffsetFromPthread(int tidOffset);

    public final void g(int i16, Thread thread) {
        g gVar = f34060c;
        synchronized (((Map) gVar.getValue())) {
        }
    }
}

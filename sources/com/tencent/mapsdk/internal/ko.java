package com.tencent.mapsdk.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Printer;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.Util;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public final class ko {

    /* renamed from: a, reason: collision with root package name */
    private static final Handler f31564a;

    /* renamed from: b, reason: collision with root package name */
    private static c f31565b;

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f31566c;

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f31567d;

    public static abstract class a<T> implements Callback<T>, Runnable {
        @Override // com.tencent.map.tools.Callback
        public abstract void callback(T t16);

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public static class b extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        public static final String f31569a = "tms-dsp";

        /* renamed from: h, reason: collision with root package name */
        private static final int f31570h = 1;

        /* renamed from: i, reason: collision with root package name */
        private static final int f31571i = 300;

        /* renamed from: b, reason: collision with root package name */
        private boolean f31572b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f31573c;

        /* renamed from: d, reason: collision with root package name */
        private volatile boolean f31574d;

        /* renamed from: e, reason: collision with root package name */
        private Handler f31575e;

        /* renamed from: f, reason: collision with root package name */
        private final ConcurrentLinkedQueue<a> f31576f;

        /* renamed from: g, reason: collision with root package name */
        private final ConcurrentLinkedQueue<a> f31577g;

        public class a<T> {

            /* renamed from: a, reason: collision with root package name */
            static final int f31579a = 0;

            /* renamed from: b, reason: collision with root package name */
            static final int f31580b = 1;

            /* renamed from: c, reason: collision with root package name */
            static final int f31581c = 2;

            /* renamed from: d, reason: collision with root package name */
            static final int f31582d = 3;

            /* renamed from: e, reason: collision with root package name */
            static final int f31583e = 4;

            /* renamed from: f, reason: collision with root package name */
            boolean f31584f;

            /* renamed from: g, reason: collision with root package name */
            d<T> f31585g;

            /* renamed from: h, reason: collision with root package name */
            final g<T> f31586h;

            /* renamed from: i, reason: collision with root package name */
            a<T> f31587i;

            /* renamed from: j, reason: collision with root package name */
            Future<T> f31588j;

            /* renamed from: k, reason: collision with root package name */
            T f31589k;

            /* renamed from: l, reason: collision with root package name */
            int f31590l;

            /* renamed from: m, reason: collision with root package name */
            int f31591m;

            public /* synthetic */ a(b bVar, g gVar, byte b16) {
                this(gVar);
            }

            private void b(d<T> dVar) {
                this.f31585g = dVar;
                g<T> gVar = this.f31586h;
                if (gVar != null) {
                    ((g) gVar).f31601a = new a<T>() { // from class: com.tencent.mapsdk.internal.ko.b.a.1
                        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
                        public final void callback(T t16) {
                            a.this.f31589k = t16;
                        }
                    };
                }
            }

            private void c() throws SecurityException {
                a((d) new e(null)).a();
            }

            private boolean d() throws SecurityException {
                this.f31590l++;
                lb.a(kx.f31657t).a("try time:" + this.f31590l);
                if (this.f31590l >= 2) {
                    return false;
                }
                this.f31584f = false;
                a();
                return true;
            }

            private void e() throws SecurityException {
                g<T> gVar;
                lb.a(kx.f31657t).a(new Object[0]);
                d<T> dVar = this.f31585g;
                if (dVar != null && (gVar = this.f31586h) != null) {
                    this.f31588j = dVar.a(gVar);
                }
                lb.a(kx.f31657t).a(new Object[0]);
                this.f31591m = 2;
            }

            private void f() throws SecurityException {
                lb.a(kx.f31657t).a("result:" + this.f31589k, "userCallback:" + this.f31587i);
                a<T> aVar = this.f31587i;
                if (aVar != null) {
                    aVar.callback(this.f31589k);
                }
            }

            private void g() throws SecurityException {
                lb.a(kx.f31657t).a(new Object[0]);
                Future<T> future = this.f31588j;
                if (future == null || this.f31584f) {
                    return;
                }
                if (future.isDone()) {
                    this.f31591m = 3;
                } else if (this.f31588j.isCancelled()) {
                    this.f31589k = this.f31588j.get();
                    b();
                }
            }

            private a(g<T> gVar) {
                this.f31591m = 0;
                this.f31586h = gVar;
                if (gVar == null || b.this.f31574d) {
                    this.f31584f = true;
                }
            }

            public final a<T> a(d<T> dVar) throws SecurityException {
                b.this.f31576f.add(this);
                lb.a(kx.f31657t).a("dispatchHandler:" + b.this.f31575e);
                b(dVar);
                return this;
            }

            public final void b(a<T> aVar) {
                this.f31587i = aVar;
                a();
            }

            public final void b() throws SecurityException {
                lb.a(kx.f31657t).a(new Object[0]);
                this.f31584f = true;
                Future<T> future = this.f31588j;
                if (future != null) {
                    future.cancel(false);
                }
                this.f31591m = 4;
            }

            public final void a(T t16) throws SecurityException {
                if (b.this.f31574d) {
                    return;
                }
                a((d) new f(t16)).a();
            }

            public final void a(a<T> aVar) {
                if (b.this.f31574d) {
                    return;
                }
                a((d) new f(null)).b(aVar);
            }

            public final void a(T t16, a<T> aVar) {
                a((d) new e(t16)).b(aVar);
            }

            public final void a() throws SecurityException {
                lb.a(kx.f31657t).a(new Object[0]);
                if (!this.f31584f && !b.this.f31574d) {
                    this.f31591m = 1;
                    if (b.this.f31575e != null) {
                        b.this.f31575e.sendEmptyMessage(1);
                        return;
                    }
                    return;
                }
                lb.a(kx.f31657t).a("cancelled...");
            }
        }

        public b() {
            super(f31569a);
            this.f31576f = new ConcurrentLinkedQueue<>();
            this.f31577g = new ConcurrentLinkedQueue<>();
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() throws SecurityException {
            super.onLooperPrepared();
            this.f31572b = true;
            this.f31575e = new Handler(getLooper()) { // from class: com.tencent.mapsdk.internal.ko.b.1
                @Override // android.os.Handler
                public final void dispatchMessage(Message message) {
                    super.dispatchMessage(message);
                    if (message.what == 1) {
                        try {
                            if (b.this.a()) {
                                b.this.f31575e.sendEmptyMessageDelayed(1, 300L);
                            }
                        } catch (Throwable th6) {
                            LogUtil.b("MSG_SYNC_CHECK ERR:", th6);
                        }
                    }
                }
            };
            lb.a(kx.f31657t).a("looper is prepared...");
            this.f31575e.sendEmptyMessage(1);
        }

        @Override // android.os.HandlerThread
        public final boolean quit() throws SecurityException {
            boolean zQuit = super.quit();
            if (zQuit) {
                b();
                this.f31574d = true;
            }
            return zQuit;
        }

        @Override // android.os.HandlerThread
        public final boolean quitSafely() throws SecurityException {
            boolean zQuitSafely = super.quitSafely();
            if (zQuitSafely) {
                b();
                this.f31574d = true;
            }
            return zQuitSafely;
        }

        private void a(c cVar) {
            cVar.a(f31569a, this);
        }

        private void b() throws SecurityException {
            Iterator<a> it = this.f31576f.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.b();
                }
            }
            Iterator<a> it5 = this.f31577g.iterator();
            while (it5.hasNext()) {
                a next2 = it5.next();
                if (next2 != null) {
                    next2.b();
                }
            }
            this.f31576f.clear();
            this.f31577g.clear();
            lb.a(kx.f31657t).a("cancelAll...");
            Handler handler = this.f31575e;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r6v17, types: [T, java.lang.Object] */
        public boolean a() throws SecurityException {
            boolean z16;
            a aVarPoll;
            Callable callable;
            if (!this.f31576f.isEmpty() && (aVarPoll = this.f31576f.poll()) != null && aVarPoll.f31591m == 1) {
                lb.a(kx.f31657t).a(new Object[0]);
                d<T> dVar = aVarPoll.f31585g;
                if (dVar != 0 && (callable = aVarPoll.f31586h) != null) {
                    aVarPoll.f31588j = dVar.a(callable);
                }
                lb.a(kx.f31657t).a(new Object[0]);
                aVarPoll.f31591m = 2;
                this.f31577g.add(aVarPoll);
            }
            Iterator<a> it = this.f31577g.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    int i16 = next.f31591m;
                    if (i16 == 2) {
                        try {
                            lb.a(kx.f31657t).a(new Object[0]);
                            Future<T> future = next.f31588j;
                            if (future != 0 && !next.f31584f) {
                                if (future.isDone()) {
                                    next.f31591m = 3;
                                } else if (next.f31588j.isCancelled()) {
                                    next.f31589k = next.f31588j.get();
                                    next.b();
                                }
                            }
                        } catch (InterruptedException | ExecutionException unused) {
                        }
                    } else if (i16 == 3) {
                        lb.a(kx.f31657t).a("result:" + next.f31589k, "userCallback:" + next.f31587i);
                        Callback callback = next.f31587i;
                        if (callback != null) {
                            callback.callback(next.f31589k);
                        }
                        it.remove();
                    } else if (i16 == 4) {
                        next.f31590l++;
                        lb.a(kx.f31657t).a("try time:" + next.f31590l);
                        if (next.f31590l < 2) {
                            next.f31584f = false;
                            next.a();
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            this.f31576f.offer(next);
                        }
                        it.remove();
                    }
                }
            }
            return !this.f31577g.isEmpty();
        }

        public final synchronized <T> a<T> a(g<T> gVar) {
            byte b16;
            b16 = 0;
            lb.a(kx.f31657t).a("prepared:" + this.f31572b);
            if (!this.f31572b && !this.f31573c && !this.f31574d) {
                start();
                this.f31573c = true;
            }
            return new a<>(this, gVar, b16);
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final Map<String, HandlerThread> f31594a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final b f31595b = new b();

        /* renamed from: com.tencent.mapsdk.internal.ko$c$1, reason: invalid class name */
        public class AnonymousClass1 extends a<Map.Entry<String, HandlerThread>> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f31596a;

            public AnonymousClass1(List list) {
                this.f31596a = list;
            }

            private void a(Map.Entry<String, HandlerThread> entry) {
                HandlerThread value;
                if (entry == null || (value = entry.getValue()) == null) {
                    return;
                }
                value.quitSafely();
                this.f31596a.add(entry.getKey());
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(Object obj) {
                HandlerThread handlerThread;
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null || (handlerThread = (HandlerThread) entry.getValue()) == null) {
                    return;
                }
                handlerThread.quitSafely();
                this.f31596a.add(entry.getKey());
            }
        }

        /* renamed from: com.tencent.mapsdk.internal.ko$c$2, reason: invalid class name */
        public class AnonymousClass2 extends a<String> {
            public AnonymousClass2() {
            }

            private void a(String str) {
                if (str != null) {
                    c.this.f31594a.remove(str);
                }
            }

            @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(Object obj) {
                String str = (String) obj;
                if (str != null) {
                    c.this.f31594a.remove(str);
                }
            }
        }

        private b b() {
            return this.f31595b;
        }

        private void c() {
            if (this.f31594a.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Util.foreach(this.f31594a.entrySet(), new AnonymousClass1(arrayList));
            Util.foreach(arrayList, new AnonymousClass2());
        }

        private void a() {
            a(b.f31569a, this.f31595b);
        }

        public final void a(String str, HandlerThread handlerThread) {
            if (str == null || str.isEmpty()) {
                return;
            }
            this.f31594a.put(str, handlerThread);
        }

        private Looper a(String str) {
            String strConcat = "tms-".concat(String.valueOf(str));
            HandlerThread handlerThread = this.f31594a.get(strConcat);
            if (handlerThread == null || handlerThread.getThreadId() == -1) {
                handlerThread = new HandlerThread(strConcat);
                handlerThread.start();
                a(strConcat, handlerThread);
            }
            return handlerThread.getLooper();
        }
    }

    public interface d<T> {
        Future<T> a(g<T> gVar);
    }

    public static class e<T> implements d<T> {

        /* renamed from: a, reason: collision with root package name */
        T f31599a;

        public e(T t16) {
            this.f31599a = t16;
        }

        @Override // com.tencent.mapsdk.internal.ko.d
        public final Future<T> a(g<T> gVar) {
            return ht.a().submit(gVar, this.f31599a);
        }
    }

    public static class f<T> implements d<T> {

        /* renamed from: a, reason: collision with root package name */
        T f31600a;

        public f(T t16) {
            this.f31600a = t16;
        }

        @Override // com.tencent.mapsdk.internal.ko.d
        public final Future<T> a(g<T> gVar) {
            return ht.b().submit(gVar, this.f31600a);
        }
    }

    public static abstract class g<T> implements Runnable, Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        private a<T> f31601a;

        @Override // java.lang.Runnable
        public final void run() throws Exception {
            try {
                T tCall = call();
                a<T> aVar = this.f31601a;
                if (aVar != null) {
                    aVar.callback(tCall);
                }
            } catch (Exception unused) {
            }
        }
    }

    static {
        lb.b(kx.f31657t);
        f31564a = new Handler(Looper.getMainLooper());
        f31566c = new AtomicInteger();
    }

    public static void a(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            f31564a.post(runnable);
        } else {
            runnable.run();
        }
    }

    public static void b(final Runnable runnable) throws SecurityException {
        a((g) new g<Void>() { // from class: com.tencent.mapsdk.internal.ko.1
            private Void a() {
                runnable.run();
                return null;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                runnable.run();
                return null;
            }
        }).a((d) new e(null)).a();
    }

    private static void c(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        f31564a.removeCallbacks(runnable);
    }

    public static void d() {
        AtomicInteger atomicInteger = f31566c;
        if (atomicInteger.get() <= 0) {
            LogUtil.c(kx.f31657t, "sDispatcher clean quit finally curCnt: " + atomicInteger);
            c cVar = f31565b;
            if (cVar != null) {
                if (!cVar.f31594a.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Util.foreach(cVar.f31594a.entrySet(), cVar.new AnonymousClass1(arrayList));
                    Util.foreach(arrayList, cVar.new AnonymousClass2());
                }
                f31567d = true;
            }
            atomicInteger.set(0);
        } else {
            LogUtil.c(kx.f31657t, "sDispatcher clean quiting curCnt: " + atomicInteger);
        }
        f31564a.removeCallbacksAndMessages(null);
    }

    private static Looper e() {
        c cVar = f31565b;
        if (cVar == null) {
            return null;
        }
        return cVar.f31595b.getLooper();
    }

    public static void c() {
        f31566c.decrementAndGet();
    }

    public static void b() {
        f31566c.incrementAndGet();
    }

    public static void a(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        f31564a.postDelayed(runnable, j16);
    }

    public static Looper a(String str) {
        c cVar = f31565b;
        if (cVar == null) {
            return null;
        }
        String strConcat = "tms-".concat(String.valueOf(str));
        HandlerThread handlerThread = cVar.f31594a.get(strConcat);
        if (handlerThread == null || handlerThread.getThreadId() == -1) {
            handlerThread = new HandlerThread(strConcat);
            handlerThread.start();
            cVar.a(strConcat, handlerThread);
        }
        return handlerThread.getLooper();
    }

    public static c a() {
        return new c();
    }

    public static void a(c cVar) {
        StringBuilder sb6 = new StringBuilder("sDispatcher registerDispatcher refCnt: ");
        AtomicInteger atomicInteger = f31566c;
        sb6.append(atomicInteger.get());
        LogUtil.b(kx.f31657t, sb6.toString());
        if (cVar == null || atomicInteger.get() > 1) {
            return;
        }
        c cVar2 = f31565b;
        if (cVar2 == null || (cVar2 != null && f31567d)) {
            f31565b = cVar;
            cVar.a(b.f31569a, cVar.f31595b);
            f31567d = false;
        }
        Looper looper = f31565b.f31595b.getLooper();
        if (looper != null) {
            looper.setMessageLogging(new Printer() { // from class: com.tencent.mapsdk.internal.ko.2
                @Override // android.util.Printer
                public final void println(String str) {
                    LogUtil.c(kx.f31657t, str);
                }
            });
        }
    }

    public static <T> b.a<T> a(g<T> gVar) throws SecurityException {
        lb.a(kx.f31657t).a(gVar);
        return f31565b.f31595b.a(gVar);
    }
}

package fk;

import android.text.TextUtils;
import com.eclipsesource.mmv8.V8RuntimeException;
import com.eclipsesource.mmv8.V8ScriptException;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.c4;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public abstract class u3 implements r {

    /* renamed from: a */
    public final String f230125a;

    /* renamed from: b */
    public final Thread f230126b;

    /* renamed from: e */
    public boolean f230129e;

    /* renamed from: f */
    public volatile boolean f230130f;

    /* renamed from: g */
    public final boolean f230131g;

    /* renamed from: h */
    public q f230132h;

    /* renamed from: c */
    public final p0 f230127c = new p0(new LinkedList());

    /* renamed from: d */
    public v3 f230128d = v3.NONE;

    /* renamed from: i */
    public final o0 f230133i = new o0();

    /* renamed from: j */
    public Runnable f230134j = null;

    /* renamed from: k */
    public final Queue f230135k = new LinkedList();

    /* renamed from: l */
    public final Queue f230136l = new LinkedList();

    /* renamed from: m */
    public boolean f230137m = false;

    /* renamed from: n */
    public int f230138n = -1;

    static {
        new ThreadLocal();
    }

    public u3(String str, boolean z16) {
        String str2 = str + "@" + hashCode();
        this.f230125a = str2;
        this.f230126b = Thread.currentThread();
        this.f230131g = z16;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "V8JSRuntimeLooper <init> ignoreRemainingTaskWhenLoopEnd?%b", Boolean.valueOf(z16));
        String strB = c4.b(false);
        StringBuilder sb6 = new StringBuilder("from=");
        sb6.append(TextUtils.isEmpty(strB) ? c4.a() : strB);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
    }

    @Override // fk.r
    public void a() {
        Iterator it = this.f230135k.iterator();
        int i16 = -1;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Runnable runnable = (Runnable) it.next();
            if (this.f230131g && this.f230130f) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "LoopTask break for mLooperEnd", null);
                break;
            }
            i16++;
            if (i16 > this.f230138n) {
                this.f230138n = i16;
                t(runnable);
                if (this.f230133i.f230055a) {
                    ((LinkedBlockingDeque) this.f230133i.f230056b).pollFirst();
                }
                if (this.f230137m) {
                    break;
                }
            }
        }
        this.f230137m = true;
    }

    @Override // fk.r
    public void b(Runnable runnable) {
        this.f230134j = runnable;
    }

    @Override // fk.r
    public void c(q qVar) {
        this.f230132h = qVar;
    }

    @Override // fk.r
    public boolean d() {
        if (this.f230130f) {
            this.f230137m = true;
            return true;
        }
        synchronized (this.f230127c) {
            while (true) {
                if (!m() && !u()) {
                    break;
                }
                try {
                    this.f230127c.wait();
                    v3 v3Var = v3.RESUME;
                    v3 v3Var2 = this.f230128d;
                    if (v3Var == v3Var2) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "loop notify by reason:%s", v3Var2);
                    }
                    this.f230128d = v3.NONE;
                } catch (InterruptedException unused) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "wait interrupted ; loop end", null);
                    this.f230126b.interrupt();
                }
            }
            ((LinkedList) this.f230136l).clear();
            this.f230127c.d(this.f230136l, this.f230129e);
        }
        l();
        return false;
    }

    @Override // fk.r
    public String e() {
        return (String) ((LinkedBlockingDeque) this.f230133i.f230056b).peek();
    }

    @Override // fk.r
    public boolean f() {
        return Thread.currentThread().getId() == this.f230126b.getId();
    }

    @Override // fk.r
    public void g(Runnable runnable, long j16, final boolean z16) {
        if (runnable == null) {
            return;
        }
        if (j16 != 0) {
            throw new IllegalStateException("V8JSRuntimeLooper#scheduleDelayed not support.");
        }
        if (this.f230130f) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "scheduleDelayed but looper end", null);
            return;
        }
        synchronized (this.f230127c) {
            try {
                n(new di5.a() { // from class: fk.u3$$e
                    @Override // di5.a
                    public final Object invoke() {
                        return "scheduleDelayed: ignorePause=" + z16 + ", from=" + c4.b(false);
                    }
                });
                p0 p0Var = this.f230127c;
                p0Var.offer(runnable);
                if (z16) {
                    p0Var.f230063e = p0Var.f230062d.size() - 1;
                }
                if (!m()) {
                    this.f230127c.notify();
                }
                if (z16 && this.f230129e) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "scheduleDelayed: important task in pause state. queue.size:[%d]", Integer.valueOf(k()));
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        s();
    }

    @Override // fk.r
    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "loop start", null);
        while (!this.f230130f) {
            synchronized (this.f230127c) {
                n(new di5.a() { // from class: fk.u3$$b
                    @Override // di5.a
                    public final Object invoke() {
                        StringBuilder sb6 = new StringBuilder("loopOuter: isPaused=");
                        u3 u3Var = this.f230140d;
                        sb6.append(u3Var.m());
                        sb6.append(", waitCondition=");
                        sb6.append(u3Var.u());
                        return sb6.toString();
                    }
                });
                while (true) {
                    if (!m() && !u()) {
                        break;
                    }
                    try {
                        this.f230127c.wait();
                        n(new di5.a() { // from class: fk.u3$$c
                            @Override // di5.a
                            public final Object invoke() {
                                return "loopInner: mTaskQueueNotifyReason=" + this.f230141d.f230128d;
                            }
                        });
                        v3 v3Var = v3.RESUME;
                        v3 v3Var2 = this.f230128d;
                        if (v3Var == v3Var2) {
                            com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "loop notify by reason:%s", v3Var2);
                        }
                        this.f230128d = v3.NONE;
                    } catch (InterruptedException unused) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "wait interrupted ; loop end", null);
                        this.f230126b.interrupt();
                    }
                }
                ((LinkedList) this.f230135k).clear();
                this.f230127c.d(this.f230135k, this.f230129e);
                n(new di5.a() { // from class: fk.u3$$d
                    @Override // di5.a
                    public final Object invoke() {
                        StringBuilder sb6 = new StringBuilder("copyToWriteUnsafe: task=");
                        u3 u3Var = this.f230142d;
                        sb6.append(u3Var.f230127c.size());
                        sb6.append(", copy=");
                        sb6.append(((LinkedList) u3Var.f230135k).size());
                        return sb6.toString();
                    }
                });
            }
            o();
        }
        p();
        synchronized (this.f230127c) {
            this.f230127c.clear();
        }
    }

    @Override // fk.r
    public void i(boolean z16) {
        this.f230133i.f230055a = z16;
    }

    @Override // fk.r
    public void j(Runnable runnable, final boolean z16) {
        if (runnable == null) {
            return;
        }
        if (this.f230130f) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "schedule but looper end", null);
            return;
        }
        if (Thread.currentThread().getId() == this.f230126b.getId()) {
            t(runnable);
            if (this.f230133i.f230055a) {
                ((LinkedBlockingDeque) this.f230133i.f230056b).remove(null);
            }
        } else {
            synchronized (this.f230127c) {
                try {
                    n(new di5.a() { // from class: fk.u3$$a
                        @Override // di5.a
                        public final Object invoke() {
                            return "schedule: ignorePause=" + z16 + ", from=" + c4.b(false);
                        }
                    });
                    p0 p0Var = this.f230127c;
                    p0Var.offer(runnable);
                    if (z16) {
                        p0Var.f230063e = p0Var.f230062d.size() - 1;
                    }
                    if (!m()) {
                        this.f230128d = v3.ENQUEUE;
                        this.f230127c.notify();
                    }
                    if (z16 && this.f230129e) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "schedule: important task in pause state. queue.size:[%d]", Integer.valueOf(k()));
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }
        s();
    }

    public final int k() {
        int size;
        synchronized (this.f230127c) {
            size = this.f230127c.size();
        }
        return size;
    }

    public void l() {
        for (Runnable runnable : this.f230136l) {
            if (this.f230131g && this.f230130f) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "LoopTask break for mLooperEnd", null);
                return;
            } else {
                t(runnable);
                if (this.f230133i.f230055a) {
                    ((LinkedBlockingDeque) this.f230133i.f230056b).pollFirst();
                }
            }
        }
    }

    public synchronized boolean m() {
        boolean z16;
        z16 = false;
        if (this.f230129e) {
            if (!(this.f230127c.f230063e >= 0)) {
                z16 = true;
            }
        }
        return z16;
    }

    public void n(di5.a block) {
        ((kl0.a) ((zn.i) bv4.n0.c(zn.i.class))).getClass();
        String tag = this.f230125a;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(block, "block");
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            wi.e.f392165a.g(tag, 100, block);
        }
    }

    public void o() {
        n(new di5.a() { // from class: fk.u3$$f
            @Override // di5.a
            public final Object invoke() {
                return "loopTask: copy=" + ((LinkedList) this.f230144d.f230135k).size();
            }
        });
        this.f230138n = -1;
        this.f230137m = false;
        for (Runnable runnable : this.f230135k) {
            n(new di5.a() { // from class: fk.u3$$g
                @Override // di5.a
                public final Object invoke() {
                    return "loopTaskInner: copy=" + ((LinkedList) this.f230145d.f230135k).size();
                }
            });
            if (this.f230131g && this.f230130f) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "LoopTask break for mLooperEnd", null);
                return;
            }
            this.f230138n++;
            t(runnable);
            if (this.f230133i.f230055a) {
                ((LinkedBlockingDeque) this.f230133i.f230056b).pollFirst();
            }
            if (this.f230137m) {
                return;
            }
        }
    }

    public void p() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "loop end", null);
        Runnable runnable = this.f230134j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // fk.r
    public void pause() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "pause instance: queue.size:%d", Integer.valueOf(k()));
        synchronized (this) {
            this.f230129e = true;
        }
    }

    public void q() {
    }

    @Override // fk.r
    public void quit() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "quit", null);
        q();
        this.f230130f = true;
        this.f230126b.interrupt();
    }

    public void r() {
    }

    @Override // fk.r
    public void resume() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f230125a, "resume instance: queue.size:%d", Integer.valueOf(k()));
        synchronized (this) {
            this.f230129e = false;
        }
        r();
        synchronized (this.f230127c) {
            this.f230128d = v3.RESUME;
            this.f230127c.notify();
        }
    }

    public void s() {
    }

    public final void t(Runnable runnable) {
        String str = this.f230125a;
        try {
            runnable.run();
        } catch (V8ScriptException e16) {
            if (this.f230132h != null) {
                a aVar = ((f) this.f230132h).f229973a.f229965e;
                AtomicInteger atomicInteger = a.f229913x;
                aVar.f(e16);
            }
            if (e16.getCause() != null) {
                com.tencent.mm.sdk.platformtools.m2.e(str, "runTask V8ScriptException: %s, %s", e16, e16.getCause());
            }
        } catch (V8RuntimeException e17) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e17, "runTask", new Object[0]);
        } catch (UndeclaredThrowableException e18) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "runTask UndeclaredThrowableException: %s %s", e18, e18.getCause());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(str, th6, "runTask", new Object[0]);
            throw th6;
        }
    }

    public boolean u() {
        return this.f230127c.isEmpty();
    }
}

package vl5;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class z implements Closeable {
    public static final ExecutorService D;
    public final h0 A;
    public final y B;
    public final Set C;

    /* renamed from: d */
    public final boolean f384551d;

    /* renamed from: e */
    public final t f384552e;

    /* renamed from: g */
    public final String f384554g;

    /* renamed from: h */
    public int f384555h;

    /* renamed from: i */
    public int f384556i;

    /* renamed from: m */
    public boolean f384557m;

    /* renamed from: n */
    public final ScheduledExecutorService f384558n;

    /* renamed from: o */
    public final ExecutorService f384559o;

    /* renamed from: p */
    public final l0 f384560p;

    /* renamed from: w */
    public long f384567w;

    /* renamed from: x */
    public final m0 f384568x;

    /* renamed from: y */
    public final m0 f384569y;

    /* renamed from: z */
    public final Socket f384570z;

    /* renamed from: f */
    public final Map f384553f = new LinkedHashMap();

    /* renamed from: q */
    public long f384561q = 0;

    /* renamed from: r */
    public long f384562r = 0;

    /* renamed from: s */
    public long f384563s = 0;

    /* renamed from: t */
    public long f384564t = 0;

    /* renamed from: u */
    public long f384565u = 0;

    /* renamed from: v */
    public long f384566v = 0;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = ql5.e.f338036a;
        D = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ql5.d("OkHttp Http2Connection", true));
    }

    public z(q qVar) {
        m0 m0Var = new m0();
        this.f384568x = m0Var;
        m0 m0Var2 = new m0();
        this.f384569y = m0Var2;
        this.C = new LinkedHashSet();
        qVar.getClass();
        this.f384560p = l0.f384517a;
        this.f384551d = true;
        this.f384552e = qVar.f384535e;
        this.f384556i = 3;
        m0Var.b(7, TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        String str = qVar.f384532b;
        this.f384554g = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ql5.d(ql5.e.j("OkHttp %s Writer", str), false));
        this.f384558n = scheduledThreadPoolExecutor;
        if (qVar.f384536f != 0) {
            r rVar = new r(this);
            long j16 = qVar.f384536f;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(rVar, j16, j16, TimeUnit.MILLISECONDS);
        }
        this.f384559o = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ql5.d(ql5.e.j("OkHttp %s Push Observer", str), true));
        m0Var2.b(7, 65535);
        m0Var2.b(5, 16384);
        this.f384567w = m0Var2.a();
        this.f384570z = qVar.f384531a;
        this.A = new h0(qVar.f384534d, true);
        this.B = new y(this, new c0(qVar.f384533c, true));
    }

    public void a(b bVar, b bVar2) throws IOException {
        g0[] g0VarArr = null;
        try {
            j(bVar);
            e = null;
        } catch (IOException e16) {
            e = e16;
        }
        synchronized (this) {
            if (!this.f384553f.isEmpty()) {
                g0VarArr = (g0[]) ((LinkedHashMap) this.f384553f).values().toArray(new g0[this.f384553f.size()]);
                ((LinkedHashMap) this.f384553f).clear();
            }
        }
        if (g0VarArr != null) {
            for (g0 g0Var : g0VarArr) {
                try {
                    g0Var.c(bVar2);
                } catch (IOException e17) {
                    if (e != null) {
                        e = e17;
                    }
                }
            }
        }
        try {
            this.A.close();
        } catch (IOException e18) {
            if (e == null) {
                e = e18;
            }
        }
        try {
            this.f384570z.close();
        } catch (IOException e19) {
            e = e19;
        }
        ((ScheduledThreadPoolExecutor) this.f384558n).shutdown();
        ((ThreadPoolExecutor) this.f384559o).shutdown();
        if (e != null) {
            throw e;
        }
    }

    public final void b() {
        try {
            b bVar = b.PROTOCOL_ERROR;
            a(bVar, bVar);
        } catch (IOException unused) {
        }
    }

    public synchronized g0 c(int i16) {
        return (g0) ((LinkedHashMap) this.f384553f).get(Integer.valueOf(i16));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(b.NO_ERROR, b.CANCEL);
    }

    public final synchronized void f(ql5.b bVar) {
        if (!this.f384557m) {
            ((ThreadPoolExecutor) this.f384559o).execute(bVar);
        }
    }

    public void flush() {
        h0 h0Var = this.A;
        synchronized (h0Var) {
            if (h0Var.f384494h) {
                throw new IOException("closed");
            }
            h0Var.f384490d.flush();
        }
    }

    public synchronized g0 i(int i16) {
        g0 g0Var;
        g0Var = (g0) this.f384553f.remove(Integer.valueOf(i16));
        notifyAll();
        return g0Var;
    }

    public void j(b bVar) {
        synchronized (this.A) {
            synchronized (this) {
                if (this.f384557m) {
                    return;
                }
                this.f384557m = true;
                this.A.f(this.f384555h, bVar, ql5.e.f338036a);
            }
        }
    }

    public synchronized void k(long j16) {
        long j17 = this.f384566v + j16;
        this.f384566v = j17;
        if (j17 >= this.f384568x.a() / 2) {
            t(0, this.f384566v);
            this.f384566v = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0030, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.A.f384493g);
        r6 = r2;
        r8.f384567w -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(int r9, boolean r10, bm5.k r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            vl5.h0 r12 = r8.A
            r12.b(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L65
            monitor-enter(r8)
        L12:
            long r4 = r8.f384567w     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L30
            java.util.Map r2 = r8.f384553f     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            if (r2 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            throw r9     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
        L30:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L54
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L54
            vl5.h0 r4 = r8.A     // Catch: java.lang.Throwable -> L54
            int r4 = r4.f384493g     // Catch: java.lang.Throwable -> L54
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L54
            long r4 = r8.f384567w     // Catch: java.lang.Throwable -> L54
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L54
            long r4 = r4 - r6
            r8.f384567w = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            long r12 = r12 - r6
            vl5.h0 r4 = r8.A
            if (r10 == 0) goto L4f
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = r3
        L50:
            r4.b(r5, r9, r11, r2)
            goto Ld
        L54:
            r9 = move-exception
            goto L63
        L56:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L54
            r9.interrupt()     // Catch: java.lang.Throwable -> L54
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L54
            throw r9     // Catch: java.lang.Throwable -> L54
        L63:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            throw r9
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.z.n(int, boolean, bm5.k, long):void");
    }

    public void q(int i16, b bVar) {
        try {
            ((ScheduledThreadPoolExecutor) this.f384558n).execute(new j(this, "OkHttp %s stream %d", new Object[]{this.f384554g, Integer.valueOf(i16)}, i16, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void t(int i16, long j16) {
        try {
            ((ScheduledThreadPoolExecutor) this.f384558n).execute(new k(this, "OkHttp Window Update %s stream %d", new Object[]{this.f384554g, Integer.valueOf(i16)}, i16, j16));
        } catch (RejectedExecutionException unused) {
        }
    }
}

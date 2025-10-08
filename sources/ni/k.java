package ni;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public class k implements MessageQueue.IdleHandler {

    /* renamed from: p, reason: collision with root package name */
    public static final Map f311529p;

    /* renamed from: q, reason: collision with root package name */
    public static final k f311530q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f311531r;

    /* renamed from: m, reason: collision with root package name */
    public i f311538m;

    /* renamed from: n, reason: collision with root package name */
    public Looper f311539n;

    /* renamed from: d, reason: collision with root package name */
    public final Queue f311532d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    public final Queue f311533e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    public String f311534f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f311535g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f311536h = new HashSet();

    /* renamed from: i, reason: collision with root package name */
    public final Map f311537i = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public long f311540o = 0;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f311529p = concurrentHashMap;
        Looper mainLooper = Looper.getMainLooper();
        k kVar = (k) concurrentHashMap.get(mainLooper);
        if (kVar == null) {
            kVar = new k(mainLooper);
            concurrentHashMap.put(mainLooper, kVar);
        }
        f311530q = kVar;
        new Handler(vi.g.c("historyMsgHandlerThread", 5).getLooper());
        f311531r = false;
    }

    public k(Looper looper) {
        Objects.requireNonNull(looper);
        this.f311539n = looper;
        c();
        synchronized (this) {
            looper.getQueue().addIdleHandler(this);
        }
    }

    public static void d(qi.d dVar) {
        k kVar = f311530q;
        synchronized (kVar.f311537i) {
            ((HashMap) kVar.f311537i).remove(dVar);
        }
    }

    public void a() {
        ((ConcurrentLinkedQueue) this.f311533e).clear();
        this.f311535g = 0L;
    }

    public synchronized void b() {
        if (this.f311538m != null) {
            synchronized (this.f311536h) {
                this.f311536h.clear();
            }
            synchronized (this.f311537i) {
                ((HashMap) this.f311537i).clear();
            }
            vi.j.e("Matrix.LooperMonitor", "[onRelease] %s, origin printer:%s", this.f311539n.getThread().getName(), this.f311538m.f311523d);
            Looper looper = this.f311539n;
            synchronized (this) {
                looper.getQueue().removeIdleHandler(this);
                this.f311539n.setMessageLogging(this.f311538m.f311523d);
                this.f311539n = null;
                this.f311538m = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a A[Catch: all -> 0x0071, TryCatch #1 {, blocks: (B:5:0x0006, B:7:0x000a, B:8:0x001a, B:15:0x0026, B:17:0x003e, B:25:0x0075, B:27:0x007a, B:28:0x0096, B:30:0x00a4, B:24:0x0073), top: B:38:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0006, B:7:0x000a, B:8:0x001a, B:15:0x0026, B:17:0x003e, B:25:0x0075, B:27:0x007a, B:28:0x0096, B:30:0x00a4, B:24:0x0073), top: B:38:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void c() {
        /*
            r8 = this;
            java.lang.String r0 = "LooperPrinter might be loaded by different classloader, my = "
            monitor-enter(r8)
            r1 = 0
            r2 = 1
            r3 = 0
            boolean r4 = ni.k.f311531r     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            if (r4 != 0) goto L75
            android.os.Looper r4 = r8.f311539n     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.Class r4 = r4.getClass()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.String r5 = "mLogging"
            android.os.Looper r6 = r8.f311539n     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            java.lang.Object r4 = vi.c0.a(r4, r5, r6)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            android.util.Printer r4 = (android.util.Printer) r4     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L73
            ni.i r3 = r8.f311538m     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            if (r4 != r3) goto L22
            if (r3 == 0) goto L22
            monitor-exit(r8)
            return
        L22:
            if (r4 == 0) goto L6d
            if (r3 == 0) goto L6d
            java.lang.Class r3 = r4.getClass()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            ni.i r5 = r8.f311538m     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            boolean r3 = r3.equals(r5)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            if (r3 == 0) goto L6d
            java.lang.String r3 = "Matrix.LooperMonitor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            r5.<init>(r0)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            ni.i r0 = r8.f311538m     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            r5.append(r0)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.String r0 = ", other = "
            r5.append(r0)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.Class r0 = r4.getClass()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            r5.append(r0)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            vi.j.f(r3, r0, r5)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L71
            monitor-exit(r8)
            return
        L6d:
            r3 = r4
            goto L75
        L6f:
            r3 = r4
            goto L73
        L71:
            r0 = move-exception
            goto Lbd
        L73:
            ni.k.f311531r = r2     // Catch: java.lang.Throwable -> L71
        L75:
            ni.i r0 = r8.f311538m     // Catch: java.lang.Throwable -> L71
            r4 = 2
            if (r0 == 0) goto L96
            java.lang.String r0 = "Matrix.LooperMonitor"
            java.lang.String r5 = "maybe thread:%s printer[%s] was replace other[%s]!"
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L71
            android.os.Looper r7 = r8.f311539n     // Catch: java.lang.Throwable -> L71
            java.lang.Thread r7 = r7.getThread()     // Catch: java.lang.Throwable -> L71
            java.lang.String r7 = r7.getName()     // Catch: java.lang.Throwable -> L71
            r6[r1] = r7     // Catch: java.lang.Throwable -> L71
            ni.i r7 = r8.f311538m     // Catch: java.lang.Throwable -> L71
            r6[r2] = r7     // Catch: java.lang.Throwable -> L71
            r6[r4] = r3     // Catch: java.lang.Throwable -> L71
            vi.j.f(r0, r5, r6)     // Catch: java.lang.Throwable -> L71
        L96:
            android.os.Looper r0 = r8.f311539n     // Catch: java.lang.Throwable -> L71
            ni.i r5 = new ni.i     // Catch: java.lang.Throwable -> L71
            r5.<init>(r8, r3)     // Catch: java.lang.Throwable -> L71
            r8.f311538m = r5     // Catch: java.lang.Throwable -> L71
            r0.setMessageLogging(r5)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto Lbb
            java.lang.String r0 = "Matrix.LooperMonitor"
            java.lang.String r5 = "reset printer, originPrinter[%s] in %s"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L71
            r4[r1] = r3     // Catch: java.lang.Throwable -> L71
            android.os.Looper r1 = r8.f311539n     // Catch: java.lang.Throwable -> L71
            java.lang.Thread r1 = r1.getThread()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L71
            r4[r2] = r1     // Catch: java.lang.Throwable -> L71
            vi.j.c(r0, r5, r4)     // Catch: java.lang.Throwable -> L71
        Lbb:
            monitor-exit(r8)
            return
        Lbd:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ni.k.c():void");
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        if (SystemClock.uptimeMillis() - this.f311540o < 60000) {
            return true;
        }
        c();
        this.f311540o = SystemClock.uptimeMillis();
        return true;
    }
}

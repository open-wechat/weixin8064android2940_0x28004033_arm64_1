package vl5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes14.dex */
public final class g0 {

    /* renamed from: a */
    public long f384475a = 0;

    /* renamed from: b */
    public long f384476b;

    /* renamed from: c */
    public final int f384477c;

    /* renamed from: d */
    public final z f384478d;

    /* renamed from: e */
    public final Deque f384479e;

    /* renamed from: f */
    public boolean f384480f;

    /* renamed from: g */
    public final e0 f384481g;

    /* renamed from: h */
    public final d0 f384482h;

    /* renamed from: i */
    public final f0 f384483i;

    /* renamed from: j */
    public final f0 f384484j;

    /* renamed from: k */
    public b f384485k;

    public g0(int i16, z zVar, boolean z16, boolean z17, pl5.i0 i0Var) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f384479e = arrayDeque;
        this.f384483i = new f0(this);
        this.f384484j = new f0(this);
        this.f384485k = null;
        if (zVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.f384477c = i16;
        this.f384478d = zVar;
        this.f384476b = zVar.f384569y.a();
        e0 e0Var = new e0(this, zVar.f384568x.a());
        this.f384481g = e0Var;
        d0 d0Var = new d0(this);
        this.f384482h = d0Var;
        e0Var.f384466h = z17;
        d0Var.f384452f = z16;
        if (i0Var != null) {
            arrayDeque.add(i0Var);
        }
        if (e() && i0Var != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!e() && i0Var == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r2 = this;
            monitor-enter(r2)
            vl5.e0 r0 = r2.f384481g     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r0.f384466h     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L17
            boolean r0 = r0.f384465g     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
            vl5.d0 r0 = r2.f384482h     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r0.f384452f     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L15
            boolean r0 = r0.f384451e     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
        L15:
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            boolean r1 = r2.f()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L25
            vl5.b r0 = vl5.b.CANCEL
            r2.c(r0)
            goto L2e
        L25:
            if (r1 != 0) goto L2e
            vl5.z r0 = r2.f384478d
            int r1 = r2.f384477c
            r0.i(r1)
        L2e:
            return
        L2f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.g0.a():void");
    }

    public void b() throws IOException {
        d0 d0Var = this.f384482h;
        if (d0Var.f384451e) {
            throw new IOException("stream closed");
        }
        if (d0Var.f384452f) {
            throw new IOException("stream finished");
        }
        if (this.f384485k != null) {
            throw new n0(this.f384485k);
        }
    }

    public void c(b bVar) {
        if (d(bVar)) {
            this.f384478d.A.k(this.f384477c, bVar);
        }
    }

    public final boolean d(b bVar) {
        synchronized (this) {
            if (this.f384485k != null) {
                return false;
            }
            if (this.f384481g.f384466h && this.f384482h.f384452f) {
                return false;
            }
            this.f384485k = bVar;
            notifyAll();
            this.f384478d.i(this.f384477c);
            return true;
        }
    }

    public boolean e() {
        return this.f384478d.f384551d == ((this.f384477c & 1) == 1);
    }

    public synchronized boolean f() {
        if (this.f384485k != null) {
            return false;
        }
        e0 e0Var = this.f384481g;
        if (e0Var.f384466h || e0Var.f384465g) {
            d0 d0Var = this.f384482h;
            if (d0Var.f384452f || d0Var.f384451e) {
                if (this.f384480f) {
                    return false;
                }
            }
        }
        return true;
    }

    public void g() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}

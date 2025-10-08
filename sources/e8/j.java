package e8;

import com.tencent.wcdb.core.Database;
import java.nio.ByteBuffer;
import java.util.LinkedList;

/* loaded from: classes15.dex */
public abstract class j implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Thread f219622a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f219623b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f219624c = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f219625d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final g[] f219626e;

    /* renamed from: f, reason: collision with root package name */
    public final h[] f219627f;

    /* renamed from: g, reason: collision with root package name */
    public int f219628g;

    /* renamed from: h, reason: collision with root package name */
    public int f219629h;

    /* renamed from: i, reason: collision with root package name */
    public g f219630i;

    /* renamed from: j, reason: collision with root package name */
    public Exception f219631j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f219632k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f219633l;

    public j(g[] gVarArr, h[] hVarArr) {
        this.f219626e = gVarArr;
        this.f219628g = gVarArr.length;
        for (int i16 = 0; i16 < this.f219628g; i16++) {
            this.f219626e[i16] = new y8.i();
        }
        this.f219627f = hVarArr;
        this.f219629h = hVarArr.length;
        for (int i17 = 0; i17 < this.f219629h; i17++) {
            this.f219627f[i17] = new y8.c((y8.b) this);
        }
        i iVar = new i(this);
        this.f219622a = iVar;
        iVar.start();
    }

    @Override // e8.e
    public Object a() {
        g gVar;
        synchronized (this.f219623b) {
            try {
                Exception exc = this.f219631j;
                if (exc != null) {
                    throw exc;
                }
                j9.a.d(this.f219630i == null);
                int i16 = this.f219628g;
                if (i16 == 0) {
                    gVar = null;
                } else {
                    g[] gVarArr = this.f219626e;
                    int i17 = i16 - 1;
                    this.f219628g = i17;
                    gVar = gVarArr[i17];
                }
                this.f219630i = gVar;
            } catch (Throwable th6) {
                throw th6;
            }
        }
        return gVar;
    }

    @Override // e8.e
    public void c(Object obj) {
        g gVar = (g) obj;
        synchronized (this.f219623b) {
            try {
                Exception exc = this.f219631j;
                if (exc != null) {
                    throw exc;
                }
                boolean z16 = true;
                j9.a.a(gVar == this.f219630i);
                this.f219624c.addLast(gVar);
                if (this.f219624c.isEmpty() || this.f219629h <= 0) {
                    z16 = false;
                }
                if (z16) {
                    this.f219623b.notify();
                }
                this.f219630i = null;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    public final boolean d() {
        synchronized (this.f219623b) {
            while (!this.f219633l) {
                try {
                    if (!this.f219624c.isEmpty() && this.f219629h > 0) {
                        break;
                    }
                    this.f219623b.wait();
                } finally {
                }
            }
            if (this.f219633l) {
                return false;
            }
            g gVar = (g) this.f219624c.removeFirst();
            h[] hVarArr = this.f219627f;
            int i16 = this.f219629h - 1;
            this.f219629h = i16;
            h hVar = hVarArr[i16];
            boolean z16 = this.f219632k;
            this.f219632k = false;
            if (gVar.b(4)) {
                hVar.f219601d = 4 | hVar.f219601d;
            } else {
                if (gVar.k()) {
                    hVar.f219601d |= Integer.MIN_VALUE;
                }
                y8.b bVar = (y8.b) this;
                y8.i iVar = (y8.i) gVar;
                y8.j jVar = (y8.j) hVar;
                try {
                    ByteBuffer byteBuffer = iVar.f219617f;
                    y8.d dVarF = bVar.f(byteBuffer.array(), byteBuffer.limit(), z16);
                    long j16 = iVar.f219618g;
                    long j17 = iVar.f432811i;
                    jVar.f219620e = j16;
                    jVar.f432812f = dVarF;
                    if (j17 != Database.DictDefaultMatchValue) {
                        j16 = j17;
                    }
                    jVar.f432813g = j16;
                    jVar.f219601d &= Integer.MAX_VALUE;
                    e = null;
                } catch (y8.f e16) {
                    e = e16;
                }
                this.f219631j = e;
                if (e != null) {
                    synchronized (this.f219623b) {
                    }
                    return false;
                }
            }
            synchronized (this.f219623b) {
                if (this.f219632k || hVar.k()) {
                    e(hVar);
                } else {
                    this.f219625d.addLast(hVar);
                }
                gVar.l();
                int i17 = this.f219628g;
                this.f219628g = i17 + 1;
                this.f219626e[i17] = gVar;
            }
            return true;
        }
    }

    @Override // e8.e
    public Object dequeueOutputBuffer() {
        synchronized (this.f219623b) {
            try {
                Exception exc = this.f219631j;
                if (exc != null) {
                    throw exc;
                }
                if (this.f219625d.isEmpty()) {
                    return null;
                }
                return (h) this.f219625d.removeFirst();
            } finally {
            }
        }
    }

    public final void e(h hVar) {
        y8.j jVar = (y8.j) hVar;
        jVar.f219601d = 0;
        jVar.f432812f = null;
        int i16 = this.f219629h;
        this.f219629h = i16 + 1;
        this.f219627f[i16] = hVar;
    }

    @Override // e8.e
    public final void flush() {
        synchronized (this.f219623b) {
            this.f219632k = true;
            g gVar = this.f219630i;
            if (gVar != null) {
                gVar.l();
                int i16 = this.f219628g;
                this.f219628g = i16 + 1;
                this.f219626e[i16] = gVar;
                this.f219630i = null;
            }
            while (!this.f219624c.isEmpty()) {
                g gVar2 = (g) this.f219624c.removeFirst();
                gVar2.l();
                int i17 = this.f219628g;
                this.f219628g = i17 + 1;
                this.f219626e[i17] = gVar2;
            }
            while (!this.f219625d.isEmpty()) {
                e((h) this.f219625d.removeFirst());
            }
        }
    }

    @Override // e8.e
    public void release() throws InterruptedException {
        synchronized (this.f219623b) {
            this.f219633l = true;
            this.f219623b.notify();
        }
        try {
            this.f219622a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}

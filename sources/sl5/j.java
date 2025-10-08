package sl5;

import bm5.b0;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import pl5.d1;
import pl5.f0;
import pl5.n;
import pl5.o0;
import pl5.t;
import pl5.u0;
import vl5.n0;
import vl5.z;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final pl5.a f357302a;

    /* renamed from: b, reason: collision with root package name */
    public g f357303b;

    /* renamed from: c, reason: collision with root package name */
    public d1 f357304c;

    /* renamed from: d, reason: collision with root package name */
    public final t f357305d;

    /* renamed from: e, reason: collision with root package name */
    public final n f357306e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f357307f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f357308g;

    /* renamed from: h, reason: collision with root package name */
    public final h f357309h;

    /* renamed from: i, reason: collision with root package name */
    public int f357310i;

    /* renamed from: j, reason: collision with root package name */
    public d f357311j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f357312k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f357313l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f357314m;

    /* renamed from: n, reason: collision with root package name */
    public tl5.d f357315n;

    public j(t tVar, pl5.a aVar, n nVar, f0 f0Var, Object obj) {
        this.f357305d = tVar;
        this.f357302a = aVar;
        this.f357306e = nVar;
        this.f357307f = f0Var;
        ((o0) ql5.a.f338032a).getClass();
        this.f357309h = new h(aVar, tVar.f328618e, nVar, f0Var);
        this.f357308g = obj;
    }

    public void a(d dVar, boolean z16) {
        if (this.f357311j != null) {
            throw new IllegalStateException();
        }
        this.f357311j = dVar;
        this.f357312k = z16;
        ((ArrayList) dVar.f357287n).add(new i(this, this.f357308g));
    }

    public synchronized d b() {
        return this.f357311j;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.Socket c(boolean r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            r0 = 0
            if (r8 == 0) goto L5
            r5.f357315n = r0
        L5:
            r8 = 1
            if (r7 == 0) goto La
            r5.f357313l = r8
        La:
            sl5.d r7 = r5.f357311j
            if (r7 == 0) goto L89
            if (r6 == 0) goto L12
            r7.f357284k = r8
        L12:
            tl5.d r6 = r5.f357315n
            if (r6 != 0) goto L89
            boolean r6 = r5.f357313l
            if (r6 != 0) goto L1e
            boolean r6 = r7.f357284k
            if (r6 == 0) goto L89
        L1e:
            java.util.List r6 = r7.f357287n
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r6 = r6.size()
            r1 = 0
            r2 = r1
        L28:
            if (r2 >= r6) goto L83
            java.util.List r3 = r7.f357287n
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.Object r4 = r3.get(r2)
            java.lang.ref.Reference r4 = (java.lang.ref.Reference) r4
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L80
            r3.remove(r2)
            sl5.d r6 = r5.f357311j
            java.util.List r6 = r6.f357287n
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L7b
            sl5.d r6 = r5.f357311j
            long r2 = java.lang.System.nanoTime()
            r6.f357288o = r2
            ql5.a r6 = ql5.a.f338032a
            sl5.d r7 = r5.f357311j
            pl5.o0 r6 = (pl5.o0) r6
            r6.getClass()
            pl5.t r6 = r5.f357305d
            r6.getClass()
            boolean r2 = r7.f357284k
            if (r2 != 0) goto L6d
            int r2 = r6.f328614a
            if (r2 != 0) goto L68
            goto L6d
        L68:
            r6.notifyAll()
            r8 = r1
            goto L74
        L6d:
            java.util.Deque r6 = r6.f328617d
            java.util.ArrayDeque r6 = (java.util.ArrayDeque) r6
            r6.remove(r7)
        L74:
            if (r8 == 0) goto L7b
            sl5.d r6 = r5.f357311j
            java.net.Socket r6 = r6.f357278e
            goto L7c
        L7b:
            r6 = r0
        L7c:
            r5.f357311j = r0
            r0 = r6
            goto L89
        L80:
            int r2 = r2 + 1
            goto L28
        L83:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L89:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sl5.j.c(boolean, boolean, boolean):java.net.Socket");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final sl5.d d(int r25, int r26, int r27, int r28, boolean r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 849
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sl5.j.d(int, int, int, int, boolean):sl5.d");
    }

    public final d e(int i16, int i17, int i18, int i19, boolean z16, boolean z17) throws Throwable {
        int soTimeout;
        while (true) {
            d dVarD = d(i16, i17, i18, i19, z16);
            synchronized (this.f357305d) {
                try {
                    boolean z18 = true;
                    if (dVarD.f357285l == 0) {
                        if (!(dVarD.f357281h != null)) {
                            return dVarD;
                        }
                    }
                    if (dVarD.f357278e.isClosed() || dVarD.f357278e.isInputShutdown() || dVarD.f357278e.isOutputShutdown()) {
                        z18 = false;
                    } else {
                        z zVar = dVarD.f357281h;
                        if (zVar != null) {
                            long jNanoTime = System.nanoTime();
                            synchronized (zVar) {
                                if (!zVar.f384557m) {
                                    if (zVar.f384564t >= zVar.f384563s || jNanoTime < zVar.f384565u) {
                                    }
                                }
                                z18 = false;
                            }
                        } else if (z17) {
                            try {
                                soTimeout = dVarD.f357278e.getSoTimeout();
                                try {
                                    dVarD.f357278e.setSoTimeout(1);
                                } catch (Throwable th6) {
                                    dVarD.f357278e.setSoTimeout(soTimeout);
                                    throw th6;
                                }
                            } catch (SocketTimeoutException unused) {
                            } catch (IOException unused2) {
                            }
                            if (((b0) dVarD.f357282i).u1()) {
                                dVarD.f357278e.setSoTimeout(soTimeout);
                                z18 = false;
                            } else {
                                dVarD.f357278e.setSoTimeout(soTimeout);
                            }
                        }
                    }
                    if (z18) {
                        return dVarD;
                    }
                    f();
                } finally {
                }
            }
        }
    }

    public void f() throws IOException {
        d dVar;
        Socket socketC;
        synchronized (this.f357305d) {
            dVar = this.f357311j;
            socketC = c(true, false, false);
            if (this.f357311j != null) {
                dVar = null;
            }
        }
        ql5.e.d(socketC);
        if (dVar != null) {
            this.f357307f.getClass();
        }
    }

    public void g() throws IOException {
        d dVar;
        Socket socketC;
        synchronized (this.f357305d) {
            dVar = this.f357311j;
            socketC = c(false, true, false);
            if (this.f357311j != null) {
                dVar = null;
            }
        }
        ql5.e.d(socketC);
        if (dVar != null) {
            ql5.a aVar = ql5.a.f338032a;
            n nVar = this.f357306e;
            ((o0) aVar).getClass();
            ((u0) nVar).d(null);
            this.f357307f.getClass();
            this.f357307f.getClass();
        }
    }

    public void h(IOException iOException) throws IOException {
        d dVar;
        boolean z16;
        Socket socketC;
        synchronized (this.f357305d) {
            try {
                dVar = null;
                if (iOException instanceof n0) {
                    vl5.b bVar = ((n0) iOException).f384524d;
                    if (bVar == vl5.b.REFUSED_STREAM) {
                        int i16 = this.f357310i + 1;
                        this.f357310i = i16;
                        if (i16 > 1) {
                            this.f357304c = null;
                            z16 = true;
                        }
                        z16 = false;
                    } else {
                        if (bVar != vl5.b.CANCEL) {
                            this.f357304c = null;
                            z16 = true;
                        }
                        z16 = false;
                    }
                } else {
                    d dVar2 = this.f357311j;
                    if (dVar2 != null) {
                        if (!(dVar2.f357281h != null) || (iOException instanceof vl5.a)) {
                            if (dVar2.f357285l == 0) {
                                d1 d1Var = this.f357304c;
                                if (d1Var != null && iOException != null) {
                                    this.f357309h.a(d1Var, iOException);
                                }
                                this.f357304c = null;
                            }
                            z16 = true;
                        }
                    }
                    z16 = false;
                }
                d dVar3 = this.f357311j;
                socketC = c(z16, false, true);
                if (this.f357311j == null && this.f357312k) {
                    dVar = dVar3;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        ql5.e.d(socketC);
        if (dVar != null) {
            this.f357307f.getClass();
        }
    }

    public void i(boolean z16, tl5.d dVar, long j16, IOException iOException) throws IOException {
        d dVar2;
        Socket socketC;
        boolean z17;
        this.f357307f.getClass();
        synchronized (this.f357305d) {
            if (dVar != null) {
                if (dVar == this.f357315n) {
                    if (!z16) {
                        this.f357311j.f357285l++;
                    }
                    dVar2 = this.f357311j;
                    socketC = c(z16, false, true);
                    if (this.f357311j != null) {
                        dVar2 = null;
                    }
                    z17 = this.f357313l;
                }
            }
            throw new IllegalStateException("expected " + this.f357315n + " but was " + dVar);
        }
        ql5.e.d(socketC);
        if (dVar2 != null) {
            this.f357307f.getClass();
        }
        if (iOException != null) {
            ql5.a aVar = ql5.a.f338032a;
            n nVar = this.f357306e;
            ((o0) aVar).getClass();
            ((u0) nVar).d(iOException);
            this.f357307f.getClass();
            return;
        }
        if (z17) {
            ql5.a aVar2 = ql5.a.f338032a;
            n nVar2 = this.f357306e;
            ((o0) aVar2).getClass();
            ((u0) nVar2).d(null);
            this.f357307f.getClass();
        }
    }

    public String toString() {
        d dVarB = b();
        return dVarB != null ? dVarB.toString() : this.f357302a.toString();
    }
}

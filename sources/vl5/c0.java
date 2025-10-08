package vl5;

import java.io.Closeable;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class c0 implements Closeable {

    /* renamed from: h */
    public static final Logger f384437h = Logger.getLogger(g.class.getName());

    /* renamed from: d */
    public final bm5.m f384438d;

    /* renamed from: e */
    public final a0 f384439e;

    /* renamed from: f */
    public final boolean f384440f;

    /* renamed from: g */
    public final d f384441g;

    public c0(bm5.m mVar, boolean z16) {
        this.f384438d = mVar;
        this.f384440f = z16;
        a0 a0Var = new a0(mVar);
        this.f384439e = a0Var;
        this.f384441g = new d(4096, a0Var);
    }

    public static int a(int i16, byte b16, short s16) throws IOException {
        if ((b16 & 8) != 0) {
            i16--;
        }
        if (s16 <= i16) {
            return (short) (i16 - s16);
        }
        g.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s16), Integer.valueOf(i16));
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:569:0x0435, code lost:
    
        if (r18 == false) goto L578;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x0437, code lost:
    
        monitor-enter(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0438, code lost:
    
        r7.f384481g.f384466h = true;
        r0 = r7.f();
        r7.notifyAll();
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0443, code lost:
    
        monitor-exit(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x0444, code lost:
    
        if (r0 != false) goto L578;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0446, code lost:
    
        r7.f384478d.i(r7.f384477c);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(boolean r23, vl5.b0 r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.c0.b(boolean, vl5.b0):boolean");
    }

    public void c(b0 b0Var) throws IOException {
        if (this.f384440f) {
            if (b(true, b0Var)) {
                return;
            }
            g.b("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        bm5.o oVar = g.f384471a;
        bm5.o oVarG = this.f384438d.G(oVar.l());
        Level level = Level.FINE;
        Logger logger = f384437h;
        if (logger.isLoggable(level)) {
            logger.fine(ql5.e.j("<< CONNECTION %s", oVarG.m()));
        }
        if (oVar.equals(oVarG)) {
            return;
        }
        g.b("Expected a connection header but was %s", oVarG.t());
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f384438d.close();
    }

    public final void f(b0 b0Var, int i16, byte b16, int i17) throws IOException {
        b bVar;
        g0[] g0VarArr;
        if (i16 < 8) {
            g.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i16));
            throw null;
        }
        if (i17 != 0) {
            g.b("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        int i18 = this.f384438d.readInt();
        int i19 = this.f384438d.readInt();
        int i26 = i16 - 8;
        b[] bVarArrValues = b.values();
        int length = bVarArrValues.length;
        int i27 = 0;
        while (true) {
            if (i27 >= length) {
                bVar = null;
                break;
            }
            bVar = bVarArrValues[i27];
            if (bVar.f384427d == i19) {
                break;
            } else {
                i27++;
            }
        }
        if (bVar == null) {
            g.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i19));
            throw null;
        }
        bm5.o oVarG = bm5.o.f17067g;
        if (i26 > 0) {
            oVarG = this.f384438d.G(i26);
        }
        y yVar = (y) b0Var;
        yVar.getClass();
        oVarG.l();
        synchronized (yVar.f384550f) {
            g0VarArr = (g0[]) ((LinkedHashMap) yVar.f384550f.f384553f).values().toArray(new g0[yVar.f384550f.f384553f.size()]);
            yVar.f384550f.f384557m = true;
        }
        for (g0 g0Var : g0VarArr) {
            if (g0Var.f384477c > i18 && g0Var.e()) {
                b bVar2 = b.REFUSED_STREAM;
                synchronized (g0Var) {
                    if (g0Var.f384485k == null) {
                        g0Var.f384485k = bVar2;
                        g0Var.notifyAll();
                    }
                }
                yVar.f384550f.i(g0Var.f384477c);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0073, code lost:
    
        throw new java.io.IOException("Header index too large " + (r5 + 1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List i(int r4, short r5, byte r6, int r7) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl5.c0.i(int, short, byte, int):java.util.List");
    }

    public final void j(b0 b0Var, int i16, byte b16, int i17) throws IOException {
        if (i16 != 8) {
            g.b("TYPE_PING length != 8: %s", Integer.valueOf(i16));
            throw null;
        }
        if (i17 != 0) {
            g.b("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        int i18 = this.f384438d.readInt();
        int i19 = this.f384438d.readInt();
        boolean z16 = (b16 & 1) != 0;
        y yVar = (y) b0Var;
        yVar.getClass();
        if (!z16) {
            try {
                z zVar = yVar.f384550f;
                ((ScheduledThreadPoolExecutor) zVar.f384558n).execute(new u(zVar, true, i18, i19));
                return;
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        synchronized (yVar.f384550f) {
            try {
                if (i18 == 1) {
                    yVar.f384550f.f384562r++;
                } else if (i18 == 2) {
                    yVar.f384550f.f384564t++;
                } else if (i18 == 3) {
                    z zVar2 = yVar.f384550f;
                    zVar2.getClass();
                    zVar2.notifyAll();
                }
            } finally {
            }
        }
    }

    public final void k(b0 b0Var, int i16, byte b16, int i17) throws IOException {
        if (i17 == 0) {
            g.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s16 = (b16 & 8) != 0 ? (short) (this.f384438d.readByte() & 255) : (short) 0;
        int i18 = this.f384438d.readInt() & Integer.MAX_VALUE;
        List listI = i(a(i16 - 4, b16, s16), s16, b16, i17);
        z zVar = ((y) b0Var).f384550f;
        synchronized (zVar) {
            if (zVar.C.contains(Integer.valueOf(i18))) {
                zVar.q(i18, b.PROTOCOL_ERROR);
                return;
            }
            zVar.C.add(Integer.valueOf(i18));
            try {
                zVar.f(new m(zVar, "OkHttp %s Push Request[%s]", new Object[]{zVar.f384554g, Integer.valueOf(i18)}, i18, listI));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public final void n(b0 b0Var, int i16, byte b16, int i17) throws IOException {
        if (i16 != 4) {
            g.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i16));
            throw null;
        }
        long j16 = this.f384438d.readInt() & 2147483647L;
        if (j16 == 0) {
            g.b("windowSizeIncrement was 0", Long.valueOf(j16));
            throw null;
        }
        y yVar = (y) b0Var;
        if (i17 == 0) {
            synchronized (yVar.f384550f) {
                z zVar = yVar.f384550f;
                zVar.f384567w += j16;
                zVar.notifyAll();
            }
            return;
        }
        g0 g0VarC = yVar.f384550f.c(i17);
        if (g0VarC != null) {
            synchronized (g0VarC) {
                g0VarC.f384476b += j16;
                if (j16 > 0) {
                    g0VarC.notifyAll();
                }
            }
        }
    }
}

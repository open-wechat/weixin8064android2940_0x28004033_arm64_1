package vl5;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes14.dex */
public final class h0 implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    public static final Logger f384489m = Logger.getLogger(g.class.getName());

    /* renamed from: d, reason: collision with root package name */
    public final bm5.l f384490d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f384491e;

    /* renamed from: f, reason: collision with root package name */
    public final bm5.k f384492f;

    /* renamed from: g, reason: collision with root package name */
    public int f384493g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f384494h;

    /* renamed from: i, reason: collision with root package name */
    public final e f384495i;

    public h0(bm5.l lVar, boolean z16) {
        this.f384490d = lVar;
        this.f384491e = z16;
        bm5.k kVar = new bm5.k();
        this.f384492f = kVar;
        this.f384495i = new e(kVar);
        this.f384493g = 16384;
    }

    public synchronized void a(m0 m0Var) {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        int i16 = this.f384493g;
        int i17 = m0Var.f384520a;
        if ((i17 & 32) != 0) {
            i16 = m0Var.f384521b[5];
        }
        this.f384493g = i16;
        if (((i17 & 2) != 0 ? m0Var.f384521b[1] : -1) != -1) {
            e eVar = this.f384495i;
            int i18 = (i17 & 2) != 0 ? m0Var.f384521b[1] : -1;
            eVar.getClass();
            int iMin = Math.min(i18, 16384);
            int i19 = eVar.f384457d;
            if (i19 != iMin) {
                if (iMin < i19) {
                    eVar.f384455b = Math.min(eVar.f384455b, iMin);
                }
                eVar.f384456c = true;
                eVar.f384457d = iMin;
                int i26 = eVar.f384461h;
                if (iMin < i26) {
                    if (iMin == 0) {
                        Arrays.fill(eVar.f384458e, (Object) null);
                        eVar.f384459f = eVar.f384458e.length - 1;
                        eVar.f384460g = 0;
                        eVar.f384461h = 0;
                    } else {
                        eVar.a(i26 - iMin);
                    }
                }
            }
        }
        c(0, 0, (byte) 4, (byte) 1);
        this.f384490d.flush();
    }

    public synchronized void b(boolean z16, int i16, bm5.k kVar, int i17) {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        c(i16, i17, (byte) 0, z16 ? (byte) 1 : (byte) 0);
        if (i17 > 0) {
            this.f384490d.C1(kVar, i17);
        }
    }

    public void c(int i16, int i17, byte b16, byte b17) {
        Level level = Level.FINE;
        Logger logger = f384489m;
        if (logger.isLoggable(level)) {
            logger.fine(g.a(false, i16, i17, b16, b17));
        }
        int i18 = this.f384493g;
        if (i17 > i18) {
            Object[] objArr = {Integer.valueOf(i18), Integer.valueOf(i17)};
            bm5.o oVar = g.f384471a;
            throw new IllegalArgumentException(ql5.e.j("FRAME_SIZE_ERROR length > %d: %d", objArr));
        }
        if ((Integer.MIN_VALUE & i16) != 0) {
            Object[] objArr2 = {Integer.valueOf(i16)};
            bm5.o oVar2 = g.f384471a;
            throw new IllegalArgumentException(ql5.e.j("reserved bit set: %s", objArr2));
        }
        bm5.l lVar = this.f384490d;
        lVar.e((i17 >>> 16) & 255);
        lVar.e((i17 >>> 8) & 255);
        lVar.e(i17 & 255);
        lVar.e(b16 & 255);
        lVar.e(b17 & 255);
        lVar.m(i16 & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f384494h = true;
        this.f384490d.close();
    }

    public synchronized void f(int i16, b bVar, byte[] bArr) {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        if (bVar.f384427d == -1) {
            bm5.o oVar = g.f384471a;
            throw new IllegalArgumentException(ql5.e.j("errorCode.httpCode == -1", new Object[0]));
        }
        c(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.f384490d.m(i16);
        this.f384490d.m(bVar.f384427d);
        if (bArr.length > 0) {
            this.f384490d.write(bArr);
        }
        this.f384490d.flush();
    }

    public void i(boolean z16, int i16, List list) throws IOException {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        this.f384495i.d(list);
        bm5.k kVar = this.f384492f;
        long j16 = kVar.f17066e;
        int iMin = (int) Math.min(this.f384493g, j16);
        long j17 = iMin;
        byte b16 = j16 == j17 ? (byte) 4 : (byte) 0;
        if (z16) {
            b16 = (byte) (b16 | 1);
        }
        c(i16, iMin, (byte) 1, b16);
        this.f384490d.C1(kVar, j17);
        if (j16 > j17) {
            q(i16, j16 - j17);
        }
    }

    public synchronized void j(boolean z16, int i16, int i17) {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        c(0, 8, (byte) 6, z16 ? (byte) 1 : (byte) 0);
        this.f384490d.m(i16);
        this.f384490d.m(i17);
        this.f384490d.flush();
    }

    public synchronized void k(int i16, b bVar) {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        if (bVar.f384427d == -1) {
            throw new IllegalArgumentException();
        }
        c(i16, 4, (byte) 3, (byte) 0);
        this.f384490d.m(bVar.f384427d);
        this.f384490d.flush();
    }

    public synchronized void n(int i16, long j16) {
        if (this.f384494h) {
            throw new IOException("closed");
        }
        if (j16 == 0 || j16 > 2147483647L) {
            Object[] objArr = {Long.valueOf(j16)};
            bm5.o oVar = g.f384471a;
            throw new IllegalArgumentException(ql5.e.j("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", objArr));
        }
        c(i16, 4, (byte) 8, (byte) 0);
        this.f384490d.m((int) j16);
        this.f384490d.flush();
    }

    public final void q(int i16, long j16) {
        while (j16 > 0) {
            int iMin = (int) Math.min(this.f384493g, j16);
            long j17 = iMin;
            j16 -= j17;
            c(i16, iMin, (byte) 9, j16 == 0 ? (byte) 4 : (byte) 0);
            this.f384490d.C1(this.f384492f, j17);
        }
    }
}

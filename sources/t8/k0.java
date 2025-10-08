package t8;

import android.media.MediaCodec;
import com.google.android.exoplayer2.Format;
import java.io.EOFException;
import java.nio.ByteBuffer;

/* loaded from: classes15.dex */
public final class k0 implements g8.o {

    /* renamed from: a */
    public final h9.b f362174a;

    /* renamed from: b */
    public final int f362175b;

    /* renamed from: c */
    public final h0 f362176c;

    /* renamed from: d */
    public final g0 f362177d;

    /* renamed from: e */
    public final j9.p f362178e;

    /* renamed from: f */
    public i0 f362179f;

    /* renamed from: g */
    public i0 f362180g;

    /* renamed from: h */
    public i0 f362181h;

    /* renamed from: i */
    public Format f362182i;

    /* renamed from: j */
    public long f362183j;

    /* renamed from: k */
    public boolean f362184k;

    /* renamed from: l */
    public j0 f362185l;

    public k0(h9.b bVar) {
        this.f362174a = bVar;
        int i16 = ((h9.o) bVar).f259998b;
        this.f362175b = i16;
        this.f362176c = new h0();
        this.f362177d = new g0();
        this.f362178e = new j9.p(32);
        i0 i0Var = new i0(0L, i16);
        this.f362179f = i0Var;
        this.f362180g = i0Var;
        this.f362181h = i0Var;
    }

    @Override // g8.o
    public void a(Format format) {
        boolean z16;
        if (format == null) {
            format = null;
        }
        h0 h0Var = this.f362176c;
        synchronized (h0Var) {
            z16 = false;
            if (format == null) {
                h0Var.f362160p = true;
            } else {
                h0Var.f362160p = false;
                if (!j9.d0.a(format, h0Var.f362161q)) {
                    h0Var.f362161q = format;
                    z16 = true;
                }
            }
        }
        j0 j0Var = this.f362185l;
        if (j0Var == null || !z16) {
            return;
        }
        j0Var.b(format);
    }

    @Override // g8.o
    public int b(g8.f fVar, int i16, boolean z16) throws InterruptedException, EOFException {
        int iJ = j(i16);
        i0 i0Var = this.f362181h;
        h9.a aVar = i0Var.f362166d;
        int iC = ((g8.b) fVar).c(aVar.f259945a, ((int) (this.f362183j - i0Var.f362163a)) + aVar.f259946b, iJ);
        if (iC == -1) {
            if (z16) {
                return -1;
            }
            throw new EOFException();
        }
        long j16 = this.f362183j + iC;
        this.f362183j = j16;
        i0 i0Var2 = this.f362181h;
        if (j16 == i0Var2.f362164b) {
            this.f362181h = i0Var2.f362167e;
        }
        return iC;
    }

    @Override // g8.o
    public void c(long j16, int i16, int i17, int i18, g8.n nVar) {
        boolean z16;
        if (this.f362184k) {
            if ((i16 & 1) == 0) {
                return;
            }
            h0 h0Var = this.f362176c;
            synchronized (h0Var) {
                if (h0Var.f362153i == 0) {
                    z16 = j16 > h0Var.f362157m;
                } else if (Math.max(h0Var.f362157m, h0Var.d(h0Var.f362156l)) >= j16) {
                    z16 = false;
                } else {
                    int i19 = h0Var.f362153i;
                    int iE = h0Var.e(i19 - 1);
                    while (i19 > h0Var.f362156l && h0Var.f362150f[iE] >= j16) {
                        i19--;
                        iE--;
                        if (iE == -1) {
                            iE = h0Var.f362145a - 1;
                        }
                    }
                    h0Var.b(h0Var.f362154j + i19);
                    z16 = true;
                }
            }
            if (!z16) {
                return;
            } else {
                this.f362184k = false;
            }
        }
        long j17 = j16 + 0;
        long j18 = (this.f362183j - i17) - i18;
        h0 h0Var2 = this.f362176c;
        synchronized (h0Var2) {
            if (h0Var2.f362159o) {
                if ((i16 & 1) == 0) {
                    return;
                } else {
                    h0Var2.f362159o = false;
                }
            }
            j9.a.d(!h0Var2.f362160p);
            synchronized (h0Var2) {
                h0Var2.f362158n = Math.max(h0Var2.f362158n, j17);
                int iE2 = h0Var2.e(h0Var2.f362153i);
                h0Var2.f362150f[iE2] = j17;
                long[] jArr = h0Var2.f362147c;
                jArr[iE2] = j18;
                h0Var2.f362148d[iE2] = i17;
                h0Var2.f362149e[iE2] = i16;
                h0Var2.f362151g[iE2] = nVar;
                h0Var2.f362152h[iE2] = h0Var2.f362161q;
                h0Var2.f362146b[iE2] = h0Var2.f362162r;
                int i26 = h0Var2.f362153i + 1;
                h0Var2.f362153i = i26;
                int i27 = h0Var2.f362145a;
                if (i26 == i27) {
                    int i28 = i27 + 1000;
                    int[] iArr = new int[i28];
                    long[] jArr2 = new long[i28];
                    long[] jArr3 = new long[i28];
                    int[] iArr2 = new int[i28];
                    int[] iArr3 = new int[i28];
                    g8.n[] nVarArr = new g8.n[i28];
                    Format[] formatArr = new Format[i28];
                    int i29 = h0Var2.f362155k;
                    int i36 = i27 - i29;
                    System.arraycopy(jArr, i29, jArr2, 0, i36);
                    System.arraycopy(h0Var2.f362150f, h0Var2.f362155k, jArr3, 0, i36);
                    System.arraycopy(h0Var2.f362149e, h0Var2.f362155k, iArr2, 0, i36);
                    System.arraycopy(h0Var2.f362148d, h0Var2.f362155k, iArr3, 0, i36);
                    System.arraycopy(h0Var2.f362151g, h0Var2.f362155k, nVarArr, 0, i36);
                    System.arraycopy(h0Var2.f362152h, h0Var2.f362155k, formatArr, 0, i36);
                    System.arraycopy(h0Var2.f362146b, h0Var2.f362155k, iArr, 0, i36);
                    int i37 = h0Var2.f362155k;
                    System.arraycopy(h0Var2.f362147c, 0, jArr2, i36, i37);
                    System.arraycopy(h0Var2.f362150f, 0, jArr3, i36, i37);
                    System.arraycopy(h0Var2.f362149e, 0, iArr2, i36, i37);
                    System.arraycopy(h0Var2.f362148d, 0, iArr3, i36, i37);
                    System.arraycopy(h0Var2.f362151g, 0, nVarArr, i36, i37);
                    System.arraycopy(h0Var2.f362152h, 0, formatArr, i36, i37);
                    System.arraycopy(h0Var2.f362146b, 0, iArr, i36, i37);
                    h0Var2.f362147c = jArr2;
                    h0Var2.f362150f = jArr3;
                    h0Var2.f362149e = iArr2;
                    h0Var2.f362148d = iArr3;
                    h0Var2.f362151g = nVarArr;
                    h0Var2.f362152h = formatArr;
                    h0Var2.f362146b = iArr;
                    h0Var2.f362155k = 0;
                    h0Var2.f362153i = h0Var2.f362145a;
                    h0Var2.f362145a = i28;
                }
            }
        }
    }

    @Override // g8.o
    public void d(j9.p pVar, int i16) {
        while (i16 > 0) {
            int iJ = j(i16);
            i0 i0Var = this.f362181h;
            h9.a aVar = i0Var.f362166d;
            pVar.b(aVar.f259945a, ((int) (this.f362183j - i0Var.f362163a)) + aVar.f259946b, iJ);
            i16 -= iJ;
            long j16 = this.f362183j + iJ;
            this.f362183j = j16;
            i0 i0Var2 = this.f362181h;
            if (j16 == i0Var2.f362164b) {
                this.f362181h = i0Var2.f362167e;
            }
        }
    }

    public boolean e(long j16, boolean z16, boolean z17) {
        h0 h0Var = this.f362176c;
        synchronized (h0Var) {
            int iE = h0Var.e(h0Var.f362156l);
            if (h0Var.f() && j16 >= h0Var.f362150f[iE] && (j16 <= h0Var.f362158n || z17)) {
                int iC = h0Var.c(iE, h0Var.f362153i - h0Var.f362156l, j16, z16);
                if (iC == -1) {
                    return false;
                }
                h0Var.f362156l += iC;
                return true;
            }
            return false;
        }
    }

    public final void f(long j16) {
        i0 i0Var;
        if (j16 == -1) {
            return;
        }
        while (true) {
            i0Var = this.f362179f;
            if (j16 < i0Var.f362164b) {
                break;
            }
            h9.b bVar = this.f362174a;
            h9.a aVar = i0Var.f362166d;
            h9.o oVar = (h9.o) bVar;
            synchronized (oVar) {
                h9.a[] aVarArr = oVar.f259999c;
                aVarArr[0] = aVar;
                oVar.a(aVarArr);
            }
            i0 i0Var2 = this.f362179f;
            i0Var2.f362166d = null;
            i0 i0Var3 = i0Var2.f362167e;
            i0Var2.f362167e = null;
            this.f362179f = i0Var3;
        }
        if (this.f362180g.f362163a < i0Var.f362163a) {
            this.f362180g = i0Var;
        }
    }

    public void g(long j16, boolean z16, boolean z17) {
        long jA;
        int i16;
        h0 h0Var = this.f362176c;
        synchronized (h0Var) {
            int i17 = h0Var.f362153i;
            jA = -1;
            if (i17 != 0) {
                long[] jArr = h0Var.f362150f;
                int i18 = h0Var.f362155k;
                if (j16 >= jArr[i18]) {
                    int iC = h0Var.c(i18, (!z17 || (i16 = h0Var.f362156l) == i17) ? i17 : i16 + 1, j16, z16);
                    if (iC != -1) {
                        jA = h0Var.a(iC);
                    }
                }
            }
        }
        f(jA);
    }

    public void h() {
        long jA;
        h0 h0Var = this.f362176c;
        synchronized (h0Var) {
            int i16 = h0Var.f362153i;
            if (i16 == 0) {
                jA = -1;
            } else {
                jA = h0Var.a(i16);
            }
        }
        f(jA);
    }

    public Format i() {
        Format format;
        h0 h0Var = this.f362176c;
        synchronized (h0Var) {
            format = h0Var.f362160p ? null : h0Var.f362161q;
        }
        return format;
    }

    public final int j(int i16) {
        h9.a aVar;
        i0 i0Var = this.f362181h;
        if (!i0Var.f362165c) {
            h9.o oVar = (h9.o) this.f362174a;
            synchronized (oVar) {
                oVar.f260001e++;
                int i17 = oVar.f260002f;
                if (i17 > 0) {
                    h9.a[] aVarArr = oVar.f260003g;
                    int i18 = i17 - 1;
                    oVar.f260002f = i18;
                    aVar = aVarArr[i18];
                    aVarArr[i18] = null;
                } else {
                    aVar = new h9.a(new byte[oVar.f259998b], 0);
                }
            }
            i0 i0Var2 = new i0(this.f362181h.f362164b, this.f362175b);
            i0Var.f362166d = aVar;
            i0Var.f362167e = i0Var2;
            i0Var.f362165c = true;
        }
        return Math.min(i16, (int) (this.f362181h.f362164b - this.f362183j));
    }

    public int k(c8.s sVar, e8.g gVar, boolean z16, boolean z17, long j16) {
        int iR;
        int i16;
        char c16;
        h0 h0Var = this.f362176c;
        Format format = this.f362182i;
        g0 g0Var = this.f362177d;
        synchronized (h0Var) {
            iR = 1;
            if (h0Var.f()) {
                int iE = h0Var.e(h0Var.f362156l);
                if (!z16 && h0Var.f362152h[iE] == format) {
                    if (gVar.f219617f == null && gVar.f219619h == 0) {
                        c16 = '\ufffd';
                    } else {
                        gVar.f219618g = h0Var.f362150f[iE];
                        gVar.f219601d = h0Var.f362149e[iE];
                        g0Var.f362140a = h0Var.f362148d[iE];
                        g0Var.f362141b = h0Var.f362147c[iE];
                        g0Var.f362142c = h0Var.f362151g[iE];
                        h0Var.f362156l++;
                        c16 = '\ufffc';
                    }
                }
                sVar.f20607a = h0Var.f362152h[iE];
                c16 = '\ufffb';
            } else if (z17) {
                gVar.f219601d = 4;
                c16 = '\ufffc';
            } else {
                Format format2 = h0Var.f362161q;
                if (format2 == null || (!z16 && format2 == format)) {
                    c16 = '\ufffd';
                } else {
                    sVar.f20607a = format2;
                    c16 = '\ufffb';
                }
            }
        }
        if (c16 == '\ufffb') {
            this.f362182i = sVar.f20607a;
            return -5;
        }
        if (c16 != '\ufffc') {
            if (c16 == '\ufffd') {
                return -3;
            }
            throw new IllegalStateException();
        }
        if (gVar.b(4)) {
            return -4;
        }
        if (gVar.f219618g < j16) {
            gVar.f219601d |= Integer.MIN_VALUE;
        }
        if (gVar.b(1073741824)) {
            g0 g0Var2 = this.f362177d;
            long j17 = g0Var2.f362141b;
            j9.p pVar = this.f362178e;
            pVar.t(1);
            l(j17, pVar.f278621a, 1);
            long j18 = j17 + 1;
            byte b16 = pVar.f278621a[0];
            boolean z18 = (b16 & 128) != 0;
            int i17 = b16 & 127;
            e8.d dVar = gVar.f219616e;
            if (dVar.f219604a == null) {
                dVar.f219604a = new byte[16];
            }
            l(j18, dVar.f219604a, i17);
            long j19 = j18 + i17;
            if (z18) {
                pVar.t(2);
                l(j19, pVar.f278621a, 2);
                j19 += 2;
                iR = pVar.r();
            }
            e8.d dVar2 = gVar.f219616e;
            int[] iArr = dVar2.f219605b;
            if (iArr == null || iArr.length < iR) {
                iArr = new int[iR];
            }
            int[] iArr2 = dVar2.f219606c;
            if (iArr2 == null || iArr2.length < iR) {
                iArr2 = new int[iR];
            }
            if (z18) {
                int i18 = iR * 6;
                pVar.t(i18);
                l(j19, pVar.f278621a, i18);
                j19 += i18;
                pVar.w(0);
                for (i16 = 0; i16 < iR; i16++) {
                    iArr[i16] = pVar.r();
                    iArr2[i16] = pVar.p();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = g0Var2.f362140a - ((int) (j19 - g0Var2.f362141b));
            }
            g8.n nVar = g0Var2.f362142c;
            byte[] bArr = nVar.f236678b;
            byte[] bArr2 = dVar2.f219604a;
            dVar2.f219605b = iArr;
            dVar2.f219606c = iArr2;
            dVar2.f219604a = bArr2;
            int i19 = nVar.f236677a;
            int i26 = nVar.f236679c;
            int i27 = nVar.f236680d;
            int i28 = j9.d0.f278579a;
            if (i28 >= 16) {
                MediaCodec.CryptoInfo cryptoInfo = dVar2.f219607d;
                cryptoInfo.numSubSamples = iR;
                cryptoInfo.numBytesOfClearData = iArr;
                cryptoInfo.numBytesOfEncryptedData = iArr2;
                cryptoInfo.key = bArr;
                cryptoInfo.iv = bArr2;
                cryptoInfo.mode = i19;
                if (i28 >= 24) {
                    e8.c cVar = dVar2.f219608e;
                    MediaCodec.CryptoInfo.Pattern pattern = cVar.f219603b;
                    pattern.set(i26, i27);
                    cVar.f219602a.setPattern(pattern);
                }
            }
            long j26 = g0Var2.f362141b;
            int i29 = (int) (j19 - j26);
            g0Var2.f362141b = j26 + i29;
            g0Var2.f362140a -= i29;
        }
        gVar.n(this.f362177d.f362140a);
        g0 g0Var3 = this.f362177d;
        long j27 = g0Var3.f362141b;
        ByteBuffer byteBuffer = gVar.f219617f;
        int i36 = g0Var3.f362140a;
        while (true) {
            i0 i0Var = this.f362180g;
            if (j27 < i0Var.f362164b) {
                break;
            }
            this.f362180g = i0Var.f362167e;
        }
        while (i36 > 0) {
            int iMin = Math.min(i36, (int) (this.f362180g.f362164b - j27));
            i0 i0Var2 = this.f362180g;
            h9.a aVar = i0Var2.f362166d;
            byteBuffer.put(aVar.f259945a, ((int) (j27 - i0Var2.f362163a)) + aVar.f259946b, iMin);
            i36 -= iMin;
            j27 += iMin;
            i0 i0Var3 = this.f362180g;
            if (j27 == i0Var3.f362164b) {
                this.f362180g = i0Var3.f362167e;
            }
        }
        return -4;
    }

    public final void l(long j16, byte[] bArr, int i16) {
        while (true) {
            i0 i0Var = this.f362180g;
            if (j16 < i0Var.f362164b) {
                break;
            } else {
                this.f362180g = i0Var.f362167e;
            }
        }
        int i17 = i16;
        while (i17 > 0) {
            int iMin = Math.min(i17, (int) (this.f362180g.f362164b - j16));
            i0 i0Var2 = this.f362180g;
            h9.a aVar = i0Var2.f362166d;
            System.arraycopy(aVar.f259945a, ((int) (j16 - i0Var2.f362163a)) + aVar.f259946b, bArr, i16 - i17, iMin);
            i17 -= iMin;
            j16 += iMin;
            i0 i0Var3 = this.f362180g;
            if (j16 == i0Var3.f362164b) {
                this.f362180g = i0Var3.f362167e;
            }
        }
    }

    public void m(boolean z16) {
        h0 h0Var = this.f362176c;
        int i16 = 0;
        h0Var.f362153i = 0;
        h0Var.f362154j = 0;
        h0Var.f362155k = 0;
        h0Var.f362156l = 0;
        h0Var.f362159o = true;
        h0Var.f362157m = Long.MIN_VALUE;
        h0Var.f362158n = Long.MIN_VALUE;
        if (z16) {
            h0Var.f362161q = null;
            h0Var.f362160p = true;
        }
        i0 i0Var = this.f362179f;
        boolean z17 = i0Var.f362165c;
        h9.b bVar = this.f362174a;
        int i17 = this.f362175b;
        if (z17) {
            i0 i0Var2 = this.f362181h;
            boolean z18 = i0Var2.f362165c;
            int i18 = (z18 ? 1 : 0) + (((int) (i0Var2.f362163a - i0Var.f362163a)) / i17);
            h9.a[] aVarArr = new h9.a[i18];
            while (i16 < i18) {
                aVarArr[i16] = i0Var.f362166d;
                i0Var.f362166d = null;
                i0 i0Var3 = i0Var.f362167e;
                i0Var.f362167e = null;
                i16++;
                i0Var = i0Var3;
            }
            ((h9.o) bVar).a(aVarArr);
        }
        i0 i0Var4 = new i0(0L, i17);
        this.f362179f = i0Var4;
        this.f362180g = i0Var4;
        this.f362181h = i0Var4;
        this.f362183j = 0L;
        ((h9.o) bVar).b();
    }

    public void n() {
        h0 h0Var = this.f362176c;
        synchronized (h0Var) {
            h0Var.f362156l = 0;
        }
        this.f362180g = this.f362179f;
    }
}

package i8;

import android.util.SparseArray;
import c8.x;
import com.tencent.mapsdk.internal.rv;
import g8.o;
import j9.d0;
import j9.n;
import j9.p;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes15.dex */
public final class i implements g8.e {
    public static final byte[] Z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: a0, reason: collision with root package name */
    public static final byte[] f268177a0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: b0, reason: collision with root package name */
    public static final byte[] f268178b0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(Charset.forName(rv.f32703b));

    /* renamed from: c0, reason: collision with root package name */
    public static final byte[] f268179c0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: d0, reason: collision with root package name */
    public static final long f268180d0 = 10000;

    /* renamed from: e0, reason: collision with root package name */
    public static final byte[] f268181e0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* renamed from: f0, reason: collision with root package name */
    public static final UUID f268182f0 = new UUID(72057594037932032L, -9223371306706625679L);
    public long A;
    public j9.i B;
    public j9.i C;
    public boolean D;
    public int E;
    public long F;
    public long G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int[] f268183J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public byte S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public g8.g Y;

    /* renamed from: a, reason: collision with root package name */
    public final d f268184a;

    /* renamed from: b, reason: collision with root package name */
    public final k f268185b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f268186c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f268187d;

    /* renamed from: e, reason: collision with root package name */
    public final p f268188e;

    /* renamed from: f, reason: collision with root package name */
    public final p f268189f;

    /* renamed from: g, reason: collision with root package name */
    public final p f268190g;

    /* renamed from: h, reason: collision with root package name */
    public final p f268191h;

    /* renamed from: i, reason: collision with root package name */
    public final p f268192i;

    /* renamed from: j, reason: collision with root package name */
    public final p f268193j;

    /* renamed from: k, reason: collision with root package name */
    public final p f268194k;

    /* renamed from: l, reason: collision with root package name */
    public final p f268195l;

    /* renamed from: m, reason: collision with root package name */
    public final p f268196m;

    /* renamed from: n, reason: collision with root package name */
    public ByteBuffer f268197n;

    /* renamed from: o, reason: collision with root package name */
    public long f268198o;

    /* renamed from: p, reason: collision with root package name */
    public long f268199p;

    /* renamed from: q, reason: collision with root package name */
    public long f268200q;

    /* renamed from: r, reason: collision with root package name */
    public long f268201r;

    /* renamed from: s, reason: collision with root package name */
    public long f268202s;

    /* renamed from: t, reason: collision with root package name */
    public h f268203t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f268204u;

    /* renamed from: v, reason: collision with root package name */
    public int f268205v;

    /* renamed from: w, reason: collision with root package name */
    public long f268206w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f268207x;

    /* renamed from: y, reason: collision with root package name */
    public long f268208y;

    /* renamed from: z, reason: collision with root package name */
    public long f268209z;

    public i(int i16) {
        c cVar = new c();
        this.f268199p = -1L;
        this.f268200q = -9223372036854775807L;
        this.f268201r = -9223372036854775807L;
        this.f268202s = -9223372036854775807L;
        this.f268208y = -1L;
        this.f268209z = -1L;
        this.A = -9223372036854775807L;
        this.f268184a = cVar;
        cVar.f268145d = new g(this, null);
        this.f268187d = (i16 & 1) == 0;
        this.f268185b = new k();
        this.f268186c = new SparseArray();
        this.f268190g = new p(4);
        this.f268191h = new p(ByteBuffer.allocate(4).putInt(-1).array());
        this.f268192i = new p(4);
        this.f268188e = new p(n.f278613a);
        this.f268189f = new p(4);
        this.f268193j = new p();
        this.f268194k = new p();
        this.f268195l = new p(8);
        this.f268196m = new p();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0005 A[SYNTHETIC] */
    @Override // g8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(g8.f r9, g8.k r10) throws c8.x, java.lang.InterruptedException, java.io.EOFException {
        /*
            r8 = this;
            r0 = 0
            r8.W = r0
            r1 = 1
            r2 = r1
        L5:
            if (r2 == 0) goto L3d
            boolean r3 = r8.W
            if (r3 != 0) goto L3d
            i8.d r2 = r8.f268184a
            i8.c r2 = (i8.c) r2
            boolean r2 = r2.a(r9)
            if (r2 == 0) goto L5
            r3 = r9
            g8.b r3 = (g8.b) r3
            long r3 = r3.f236653c
            boolean r5 = r8.f268207x
            if (r5 == 0) goto L28
            r8.f268209z = r3
            long r3 = r8.f268208y
            r10.f236675a = r3
            r8.f268207x = r0
        L26:
            r3 = r1
            goto L3a
        L28:
            boolean r3 = r8.f268204u
            if (r3 == 0) goto L39
            long r3 = r8.f268209z
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L39
            r10.f236675a = r3
            r8.f268209z = r5
            goto L26
        L39:
            r3 = r0
        L3a:
            if (r3 == 0) goto L5
            return r1
        L3d:
            if (r2 == 0) goto L40
            goto L41
        L40:
            r0 = -1
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.i.a(g8.f, g8.k):int");
    }

    public final void b(h hVar, long j16) {
        if ("S_TEXT/UTF8".equals(hVar.f268151a)) {
            c(hVar, "%02d:%02d:%02d,%03d", 19, 1000L, f268177a0);
        } else if ("S_TEXT/ASS".equals(hVar.f268151a)) {
            c(hVar, "%01d:%02d:%02d:%02d", 21, f268180d0, f268181e0);
        }
        hVar.O.c(j16, this.M, this.V, 0, hVar.f268157g);
        this.W = true;
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        this.f268193j.s();
    }

    public final void c(h hVar, String str, int i16, long j16, byte[] bArr) {
        byte[] bytes;
        p pVar = this.f268194k;
        byte[] bArr2 = pVar.f278621a;
        long j17 = this.G;
        if (j17 == -9223372036854775807L) {
            bytes = bArr;
        } else {
            int i17 = (int) (j17 / 3600000000L);
            long j18 = j17 - ((i17 * 3600) * 1000000);
            int i18 = (int) (j18 / 60000000);
            long j19 = j18 - ((i18 * 60) * 1000000);
            int i19 = (int) (j19 / 1000000);
            bytes = String.format(Locale.US, str, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf((int) ((j19 - (i19 * 1000000)) / j16))).getBytes(Charset.forName(rv.f32703b));
        }
        System.arraycopy(bytes, 0, bArr2, i16, bArr.length);
        hVar.O.d(pVar, pVar.f278623c);
        this.V += pVar.f278623c;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.Y = gVar;
    }

    @Override // g8.e
    public boolean e(g8.f fVar) throws InterruptedException, EOFException {
        j jVar = new j();
        g8.b bVar = (g8.b) fVar;
        long j16 = bVar.f236652b;
        long j17 = 1024;
        if (j16 != -1 && j16 <= 1024) {
            j17 = j16;
        }
        int i16 = (int) j17;
        p pVar = jVar.f268210a;
        boolean z16 = false;
        bVar.b(pVar.f278621a, 0, 4, false);
        jVar.f268211b = 4;
        for (long jN = pVar.n(); jN != 440786851; jN = ((jN << 8) & (-256)) | (pVar.f278621a[0] & 255)) {
            int i17 = jVar.f268211b + 1;
            jVar.f268211b = i17;
            if (i17 == i16) {
                return false;
            }
            bVar.b(pVar.f278621a, 0, 1, false);
        }
        long jA = jVar.a(fVar);
        long j18 = jVar.f268211b;
        if (jA != Long.MIN_VALUE && (j16 == -1 || j18 + jA < j16)) {
            while (true) {
                long j19 = jVar.f268211b;
                long j26 = j18 + jA;
                if (j19 < j26) {
                    if (jVar.a(fVar) == Long.MIN_VALUE) {
                        return z16;
                    }
                    long jA2 = jVar.a(fVar);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        break;
                    }
                    if (jA2 != 0) {
                        bVar.a((int) jA2, z16);
                        jVar.f268211b = (int) (jVar.f268211b + jA2);
                        z16 = false;
                    }
                } else if (j19 == j26) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(g8.f fVar, int i16) throws InterruptedException, EOFException {
        p pVar = this.f268190g;
        if (pVar.f278623c >= i16) {
            return;
        }
        if (pVar.a() < i16) {
            byte[] bArr = pVar.f278621a;
            pVar.u(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i16)), pVar.f278623c);
        }
        byte[] bArr2 = pVar.f278621a;
        int i17 = pVar.f278623c;
        ((g8.b) fVar).e(bArr2, i17, i16 - i17, false);
        pVar.v(i16);
    }

    public final int g(g8.f fVar, o oVar, int i16) {
        int iB;
        p pVar = this.f268193j;
        int i17 = pVar.f278623c - pVar.f278622b;
        if (i17 > 0) {
            iB = Math.min(i16, i17);
            oVar.d(pVar, iB);
        } else {
            iB = oVar.b(fVar, i16, false);
        }
        this.N += iB;
        this.V += iB;
        return iB;
    }

    public final long h(long j16) throws x {
        long j17 = this.f268200q;
        if (j17 != -9223372036854775807L) {
            return d0.i(j16, j17, 1000L);
        }
        throw new x("Can't scale timecode prior to timecodeScale being set.");
    }

    public final void i(g8.f fVar, h hVar, int i16) throws x, InterruptedException, EOFException {
        int i17;
        if ("S_TEXT/UTF8".equals(hVar.f268151a)) {
            j(fVar, Z, i16);
            return;
        }
        if ("S_TEXT/ASS".equals(hVar.f268151a)) {
            j(fVar, f268179c0, i16);
            return;
        }
        o oVar = hVar.O;
        boolean z16 = this.O;
        p pVar = this.f268193j;
        if (!z16) {
            if (hVar.f268155e) {
                this.M &= -1073741825;
                boolean z17 = this.P;
                p pVar2 = this.f268190g;
                if (!z17) {
                    ((g8.b) fVar).e(pVar2.f278621a, 0, 1, false);
                    this.N++;
                    byte b16 = pVar2.f278621a[0];
                    if ((b16 & 128) == 128) {
                        throw new x("Extension bit is set in signal byte");
                    }
                    this.S = b16;
                    this.P = true;
                }
                byte b17 = this.S;
                if ((b17 & 1) == 1) {
                    boolean z18 = (b17 & 2) == 2;
                    this.M |= 1073741824;
                    if (!this.Q) {
                        p pVar3 = this.f268195l;
                        ((g8.b) fVar).e(pVar3.f278621a, 0, 8, false);
                        this.N += 8;
                        this.Q = true;
                        pVar2.f278621a[0] = (byte) ((z18 ? 128 : 0) | 8);
                        pVar2.w(0);
                        oVar.d(pVar2, 1);
                        this.V++;
                        pVar3.w(0);
                        oVar.d(pVar3, 8);
                        this.V += 8;
                    }
                    if (z18) {
                        if (!this.R) {
                            ((g8.b) fVar).e(pVar2.f278621a, 0, 1, false);
                            this.N++;
                            pVar2.w(0);
                            this.T = pVar2.m();
                            this.R = true;
                        }
                        int i18 = this.T * 4;
                        pVar2.t(i18);
                        ((g8.b) fVar).e(pVar2.f278621a, 0, i18, false);
                        this.N += i18;
                        short s16 = (short) ((this.T / 2) + 1);
                        int i19 = (s16 * 6) + 2;
                        ByteBuffer byteBuffer = this.f268197n;
                        if (byteBuffer == null || byteBuffer.capacity() < i19) {
                            this.f268197n = ByteBuffer.allocate(i19);
                        }
                        this.f268197n.position(0);
                        this.f268197n.putShort(s16);
                        int i26 = 0;
                        int i27 = 0;
                        while (true) {
                            i17 = this.T;
                            if (i26 >= i17) {
                                break;
                            }
                            int iP = pVar2.p();
                            if (i26 % 2 == 0) {
                                this.f268197n.putShort((short) (iP - i27));
                            } else {
                                this.f268197n.putInt(iP - i27);
                            }
                            i26++;
                            i27 = iP;
                        }
                        int i28 = (i16 - this.N) - i27;
                        if (i17 % 2 == 1) {
                            this.f268197n.putInt(i28);
                        } else {
                            this.f268197n.putShort((short) i28);
                            this.f268197n.putInt(0);
                        }
                        byte[] bArrArray = this.f268197n.array();
                        p pVar4 = this.f268196m;
                        pVar4.u(bArrArray, i19);
                        oVar.d(pVar4, i19);
                        this.V += i19;
                    }
                }
            } else {
                byte[] bArr = hVar.f268156f;
                if (bArr != null) {
                    pVar.u(bArr, bArr.length);
                }
            }
            this.O = true;
        }
        int i29 = i16 + pVar.f278623c;
        if (!"V_MPEG4/ISO/AVC".equals(hVar.f268151a) && !"V_MPEGH/ISO/HEVC".equals(hVar.f268151a)) {
            while (true) {
                int i36 = this.N;
                if (i36 >= i29) {
                    break;
                } else {
                    g(fVar, oVar, i29 - i36);
                }
            }
        } else {
            p pVar5 = this.f268189f;
            byte[] bArr2 = pVar5.f278621a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i37 = hVar.P;
            int i38 = 4 - i37;
            while (this.N < i29) {
                int i39 = this.U;
                if (i39 == 0) {
                    int iMin = Math.min(i37, pVar.f278623c - pVar.f278622b);
                    ((g8.b) fVar).e(bArr2, i38 + iMin, i37 - iMin, false);
                    if (iMin > 0) {
                        pVar.b(bArr2, i38, iMin);
                    }
                    this.N += i37;
                    pVar5.w(0);
                    this.U = pVar5.p();
                    p pVar6 = this.f268188e;
                    pVar6.w(0);
                    oVar.d(pVar6, 4);
                    this.V += 4;
                } else {
                    this.U = i39 - g(fVar, oVar, i39);
                }
            }
        }
        if ("A_VORBIS".equals(hVar.f268151a)) {
            p pVar7 = this.f268191h;
            pVar7.w(0);
            oVar.d(pVar7, 4);
            this.V += 4;
        }
    }

    public final void j(g8.f fVar, byte[] bArr, int i16) throws InterruptedException, EOFException {
        int length = bArr.length + i16;
        p pVar = this.f268194k;
        if (pVar.a() < length) {
            pVar.f278621a = Arrays.copyOf(bArr, length + i16);
        } else {
            System.arraycopy(bArr, 0, pVar.f278621a, 0, bArr.length);
        }
        ((g8.b) fVar).e(pVar.f278621a, bArr.length, i16, false);
        pVar.t(length);
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        this.A = -9223372036854775807L;
        this.E = 0;
        c cVar = (c) this.f268184a;
        cVar.f268146e = 0;
        cVar.f268143b.clear();
        k kVar = cVar.f268144c;
        kVar.f268214b = 0;
        kVar.f268215c = 0;
        k kVar2 = this.f268185b;
        kVar2.f268214b = 0;
        kVar2.f268215c = 0;
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        this.f268193j.s();
    }
}

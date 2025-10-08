package pm5;

import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Arrays;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f328940s = {-1, 6, 0, 0, 115, 78, 97, 80, 112, 89};

    /* renamed from: e, reason: collision with root package name */
    public final PushbackInputStream f328941e;

    /* renamed from: f, reason: collision with root package name */
    public final b f328942f;

    /* renamed from: g, reason: collision with root package name */
    public e f328943g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f328944h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f328945i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f328946m;

    /* renamed from: n, reason: collision with root package name */
    public int f328947n;

    /* renamed from: o, reason: collision with root package name */
    public long f328948o;

    /* renamed from: p, reason: collision with root package name */
    public final int f328949p;

    /* renamed from: q, reason: collision with root package name */
    public final c f328950q;

    /* renamed from: r, reason: collision with root package name */
    public final vm5.c f328951r;

    public a(InputStream inputStream) throws IOException {
        b bVar = b.STANDARD;
        this.f328944h = new byte[1];
        this.f328948o = -1L;
        this.f328950q = new c();
        this.f328951r = new vm5.c() { // from class: pm5.a$$a
            @Override // vm5.c
            public final int a() throws IOException {
                a aVar = this.f328952a;
                int i16 = aVar.f328941e.read();
                if (i16 == -1) {
                    return -1;
                }
                aVar.a(1);
                return i16 & 255;
            }
        };
        this.f328941e = new PushbackInputStream(new g(inputStream), 1);
        this.f328949p = 32768;
        this.f328942f = bVar;
        i();
    }

    @Override // java.io.InputStream
    public int available() {
        if (this.f328946m) {
            return Math.min(this.f328947n, this.f328941e.available());
        }
        e eVar = this.f328943g;
        if (eVar != null) {
            return eVar.f298798g - eVar.f298799h;
        }
        return 0;
    }

    public final long b() throws IOException {
        byte[] bArr = new byte[4];
        int iA = h.a(this.f328941e, bArr, 0, 4);
        a(iA);
        if (iA == 4) {
            return vm5.d.c(bArr, 0, 4);
        }
        throw new IOException("Premature end of stream");
    }

    public final void c() throws IOException {
        int i16;
        long j16 = this.f328948o;
        c cVar = this.f328950q;
        if (j16 >= 0 && j16 != cVar.getValue()) {
            throw new IOException("Checksum verification failed");
        }
        this.f328948o = -1L;
        cVar.f328957a = -1;
        this.f328946m = false;
        PushbackInputStream pushbackInputStream = this.f328941e;
        int i17 = pushbackInputStream.read();
        if (i17 != -1) {
            a(1);
            i16 = i17 & 255;
        } else {
            i16 = -1;
        }
        if (i16 == -1) {
            this.f328945i = true;
            return;
        }
        if (i16 == 255) {
            pushbackInputStream.unread(i16);
            this.f222166d--;
            i();
            c();
            return;
        }
        vm5.c cVar2 = this.f328951r;
        if (i16 == 254 || (i16 > 127 && i16 <= 253)) {
            int iB = (int) vm5.d.b(cVar2, 3);
            if (iB < 0) {
                throw new IOException("Found illegal chunk with negative size");
            }
            long j17 = iB;
            long jB = h.b(pushbackInputStream, j17);
            a(jB);
            if (jB != j17) {
                throw new IOException("Premature end of stream");
            }
            c();
            return;
        }
        if (i16 >= 2 && i16 <= 127) {
            throw new IOException("Unskippable chunk with type " + i16 + " (hex " + Integer.toHexString(i16) + ") detected.");
        }
        if (i16 == 1) {
            this.f328946m = true;
            int iB2 = ((int) vm5.d.b(cVar2, 3)) - 4;
            this.f328947n = iB2;
            if (iB2 < 0) {
                throw new IOException("Found illegal chunk with negative size");
            }
            long jB2 = (b() - 2726488792L) & KeyboardMap.kValueMask;
            this.f328948o = ((jB2 << 15) | (jB2 >> 17)) & KeyboardMap.kValueMask;
            return;
        }
        if (i16 != 0) {
            throw new IOException("Unknown chunk type " + i16 + " detected.");
        }
        boolean z16 = this.f328942f.f328955d;
        long jB3 = ((int) vm5.d.b(cVar2, 3)) - (z16 ? 4L : 0L);
        if (jB3 < 0) {
            throw new IOException("Found illegal chunk with negative size");
        }
        if (z16) {
            long jB4 = (b() - 2726488792L) & KeyboardMap.kValueMask;
            this.f328948o = ((jB4 << 15) | (jB4 >> 17)) & KeyboardMap.kValueMask;
        } else {
            this.f328948o = -1L;
        }
        e eVar = new e(new vm5.b(pushbackInputStream, jB3), this.f328949p);
        this.f328943g = eVar;
        a(eVar.f222166d);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        PushbackInputStream pushbackInputStream = this.f328941e;
        try {
            e eVar = this.f328943g;
            if (eVar != null) {
                eVar.close();
                this.f328943g = null;
            }
        } finally {
            pushbackInputStream.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int f(byte[] r5, int r6, int r7) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r4.f328946m
            r1 = -1
            if (r0 == 0) goto L20
            int r0 = r4.f328947n
            int r7 = java.lang.Math.min(r0, r7)
            if (r7 != 0) goto Le
            return r1
        Le:
            java.io.PushbackInputStream r0 = r4.f328941e
            int r7 = r0.read(r5, r6, r7)
            if (r7 == r1) goto L3d
            int r0 = r4.f328947n
            int r0 = r0 - r7
            r4.f328947n = r0
            long r0 = (long) r7
            r4.a(r0)
            goto L3d
        L20:
            pm5.e r0 = r4.f328943g
            if (r0 == 0) goto L3e
            long r2 = r0.f222166d
            int r7 = r0.read(r5, r6, r7)
            if (r7 != r1) goto L35
            pm5.e r0 = r4.f328943g
            r0.close()
            r0 = 0
            r4.f328943g = r0
            goto L3d
        L35:
            pm5.e r0 = r4.f328943g
            long r0 = r0.f222166d
            long r0 = r0 - r2
            r4.a(r0)
        L3d:
            r1 = r7
        L3e:
            if (r1 <= 0) goto L45
            pm5.c r7 = r4.f328950q
            r7.update(r5, r6, r1)
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pm5.a.f(byte[], int, int):int");
    }

    public final void i() throws IOException {
        byte[] bArr = new byte[10];
        int iA = h.a(this.f328941e, bArr, 0, 10);
        a(iA);
        if (10 != iA || !Arrays.equals(bArr, f328940s)) {
            throw new IOException("Not a framed Snappy stream");
        }
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f328944h;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        int iF = f(bArr, i16, i17);
        if (iF != -1) {
            return iF;
        }
        c();
        if (this.f328945i) {
            return -1;
        }
        return f(bArr, i16, i17);
    }
}

package km5;

import java.io.IOException;
import java.io.InputStream;
import vm5.e;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class c extends em5.b {

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f291569v = {4, 34, 77, 24};

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f291570w = {42, 77, 24};

    /* renamed from: g, reason: collision with root package name */
    public final g f291573g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f291574h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f291575i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f291576m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f291577n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f291578o;

    /* renamed from: p, reason: collision with root package name */
    public InputStream f291579p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f291580q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f291581r;

    /* renamed from: u, reason: collision with root package name */
    public byte[] f291584u;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f291571e = new byte[1];

    /* renamed from: f, reason: collision with root package name */
    public final vm5.c f291572f = new vm5.c() { // from class: km5.c$$a
        @Override // vm5.c
        public final int a() {
            return this.f291585a.i();
        }
    };

    /* renamed from: s, reason: collision with root package name */
    public final d f291582s = new d();

    /* renamed from: t, reason: collision with root package name */
    public final d f291583t = new d();

    public c(InputStream inputStream, boolean z16) throws IOException {
        this.f291573g = new g(inputStream);
        this.f291574h = z16;
        b(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006f A[EDGE_INSN: B:97:0x006f->B:32:0x006f BREAK  A[LOOP:0: B:11:0x0020->B:27:0x0056], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: km5.c.b(boolean):void");
    }

    public final void c() throws IOException {
        InputStream inputStream = this.f291579p;
        d dVar = this.f291583t;
        if (inputStream != null) {
            inputStream.close();
            this.f291579p = null;
            if (this.f291575i) {
                j(dVar, "block");
                dVar.reset();
            }
        }
        long jB = vm5.d.b(this.f291572f, 4);
        boolean z16 = ((-2147483648L) & jB) != 0;
        int i16 = (int) (jB & 2147483647L);
        if (i16 < 0) {
            throw new IOException("Found illegal block with negative size");
        }
        if (i16 == 0) {
            boolean z17 = this.f291578o;
            d dVar2 = this.f291582s;
            if (z17) {
                j(dVar2, "content");
            }
            dVar2.reset();
            if (this.f291574h) {
                b(false);
                return;
            } else {
                this.f291580q = true;
                return;
            }
        }
        InputStream bVar = new vm5.b(this.f291573g, i16);
        if (this.f291575i) {
            bVar = new e(dVar, bVar);
        }
        if (z16) {
            this.f291581r = true;
            this.f291579p = bVar;
            return;
        }
        this.f291581r = false;
        b bVar2 = new b(bVar);
        if (this.f291576m) {
            byte[] bArr = this.f291584u;
            if (bVar2.f298798g != 0) {
                throw new IllegalStateException("The stream has already been read from, can't prefill anymore");
            }
            int iMin = Math.min(bVar2.f298796e, bArr.length);
            System.arraycopy(bArr, bArr.length - iMin, bVar2.f298797f, 0, iMin);
            bVar2.f298798g += iMin;
            bVar2.f298799h += iMin;
        }
        this.f291579p = bVar2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        g gVar = this.f291573g;
        try {
            InputStream inputStream = this.f291579p;
            if (inputStream != null) {
                inputStream.close();
                this.f291579p = null;
            }
        } finally {
            gVar.close();
        }
    }

    public final int f(byte[] bArr, int i16, int i17) throws IOException {
        if (this.f291581r) {
            int i18 = this.f291579p.read(bArr, i16, i17);
            a(i18);
            return i18;
        }
        InputStream inputStream = this.f291579p;
        b bVar = (b) inputStream;
        long j16 = bVar.f222166d;
        int i19 = inputStream.read(bArr, i16, i17);
        a(bVar.f222166d - j16);
        return i19;
    }

    public final int i() throws IOException {
        int i16 = this.f291573g.read();
        if (i16 == -1) {
            return -1;
        }
        a(1);
        return i16 & 255;
    }

    public final void j(d dVar, String str) throws IOException {
        byte[] bArr = new byte[4];
        int iA = h.a(this.f291573g, bArr, 0, 4);
        a(iA);
        if (4 != iA) {
            throw new IOException("Premature end of stream while reading " + str + " checksum");
        }
        if (dVar.getValue() == vm5.d.c(bArr, 0, 4)) {
            return;
        }
        throw new IOException(str + " checksum mismatch.");
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f291571e;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int iMin;
        if (i17 == 0) {
            return 0;
        }
        if (this.f291580q) {
            return -1;
        }
        int iF = f(bArr, i16, i17);
        if (iF == -1) {
            c();
            if (!this.f291580q) {
                iF = f(bArr, i16, i17);
            }
        }
        if (iF != -1) {
            if (this.f291576m && (iMin = Math.min(iF, this.f291584u.length)) > 0) {
                byte[] bArr2 = this.f291584u;
                int length = bArr2.length - iMin;
                if (length > 0) {
                    System.arraycopy(bArr2, iMin, bArr2, 0, length);
                }
                System.arraycopy(bArr, i16, this.f291584u, length, iMin);
            }
            if (this.f291578o) {
                this.f291582s.update(bArr, i16, iF);
            }
        }
        return iF;
    }
}

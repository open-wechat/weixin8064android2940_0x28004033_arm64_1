package l8;

import c8.x;
import j9.d0;
import java.io.EOFException;

/* loaded from: classes15.dex */
public final class h {

    /* renamed from: h, reason: collision with root package name */
    public static final int f296505h = d0.f("OggS");

    /* renamed from: a, reason: collision with root package name */
    public int f296506a;

    /* renamed from: b, reason: collision with root package name */
    public long f296507b;

    /* renamed from: c, reason: collision with root package name */
    public int f296508c;

    /* renamed from: d, reason: collision with root package name */
    public int f296509d;

    /* renamed from: e, reason: collision with root package name */
    public int f296510e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f296511f = new int[255];

    /* renamed from: g, reason: collision with root package name */
    public final j9.p f296512g = new j9.p(255);

    public boolean a(g8.f fVar, boolean z16) throws x, EOFException {
        j9.p pVar = this.f296512g;
        pVar.s();
        this.f296506a = 0;
        this.f296507b = 0L;
        this.f296508c = 0;
        this.f296509d = 0;
        this.f296510e = 0;
        g8.b bVar = (g8.b) fVar;
        long j16 = bVar.f236652b;
        if (!(j16 == -1 || j16 - (bVar.f236653c + ((long) bVar.f236655e)) >= 27) || !bVar.b(pVar.f278621a, 0, 27, true)) {
            if (z16) {
                return false;
            }
            throw new EOFException();
        }
        if (pVar.n() != f296505h) {
            if (z16) {
                return false;
            }
            throw new x("expected OggS capture pattern at begin of page");
        }
        if (pVar.m() != 0) {
            if (z16) {
                return false;
            }
            throw new x("unsupported bit stream revision");
        }
        this.f296506a = pVar.m();
        byte[] bArr = pVar.f278621a;
        long j17 = bArr[r2] & 255;
        long j18 = j17 | ((bArr[r4] & 255) << 8);
        long j19 = j18 | ((bArr[r2] & 255) << 16);
        long j26 = j19 | ((bArr[r4] & 255) << 24);
        long j27 = j26 | ((bArr[r2] & 255) << 32);
        long j28 = j27 | ((bArr[r4] & 255) << 40);
        pVar.f278622b = pVar.f278622b + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
        this.f296507b = j28 | ((bArr[r2] & 255) << 48) | ((255 & bArr[r4]) << 56);
        pVar.f();
        pVar.f();
        pVar.f();
        int iM = pVar.m();
        this.f296508c = iM;
        this.f296509d = iM + 27;
        pVar.s();
        bVar.b(pVar.f278621a, 0, this.f296508c, false);
        for (int i16 = 0; i16 < this.f296508c; i16++) {
            int iM2 = pVar.m();
            this.f296511f[i16] = iM2;
            this.f296510e += iM2;
        }
        return true;
    }
}

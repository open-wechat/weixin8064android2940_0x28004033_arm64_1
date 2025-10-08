package g8;

import j9.d0;
import java.io.EOFException;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class b implements f {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f236650g = new byte[4096];

    /* renamed from: a, reason: collision with root package name */
    public final h9.k f236651a;

    /* renamed from: b, reason: collision with root package name */
    public final long f236652b;

    /* renamed from: c, reason: collision with root package name */
    public long f236653c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f236654d = new byte[65536];

    /* renamed from: e, reason: collision with root package name */
    public int f236655e;

    /* renamed from: f, reason: collision with root package name */
    public int f236656f;

    public b(h9.k kVar, long j16, long j17) {
        this.f236651a = kVar;
        this.f236653c = j16;
        this.f236652b = j17;
    }

    public boolean a(int i16, boolean z16) throws InterruptedException, EOFException {
        int i17 = this.f236655e + i16;
        byte[] bArr = this.f236654d;
        if (i17 > bArr.length) {
            int i18 = d0.f278579a;
            this.f236654d = Arrays.copyOf(this.f236654d, Math.max(65536 + i17, Math.min(bArr.length * 2, i17 + 524288)));
        }
        int iMin = Math.min(this.f236656f - this.f236655e, i16);
        while (iMin < i16) {
            iMin = d(this.f236654d, this.f236655e, i16, iMin, z16);
            if (iMin == -1) {
                return false;
            }
        }
        int i19 = this.f236655e + i16;
        this.f236655e = i19;
        this.f236656f = Math.max(this.f236656f, i19);
        return true;
    }

    public boolean b(byte[] bArr, int i16, int i17, boolean z16) {
        if (!a(i17, z16)) {
            return false;
        }
        System.arraycopy(this.f236654d, this.f236655e - i17, bArr, i16, i17);
        return true;
    }

    public int c(byte[] bArr, int i16, int i17) throws InterruptedException, EOFException {
        int i18 = this.f236656f;
        int iD = 0;
        if (i18 != 0) {
            int iMin = Math.min(i18, i17);
            System.arraycopy(this.f236654d, 0, bArr, i16, iMin);
            g(iMin);
            iD = iMin;
        }
        if (iD == 0) {
            iD = d(bArr, i16, i17, 0, true);
        }
        if (iD != -1) {
            this.f236653c += iD;
        }
        return iD;
    }

    public final int d(byte[] bArr, int i16, int i17, int i18, boolean z16) throws InterruptedException, EOFException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int iA = this.f236651a.a(bArr, i16 + i18, i17 - i18);
        if (iA != -1) {
            return i18 + iA;
        }
        if (i18 == 0 && z16) {
            return -1;
        }
        throw new EOFException();
    }

    public boolean e(byte[] bArr, int i16, int i17, boolean z16) throws InterruptedException, EOFException {
        int iMin;
        int i18 = this.f236656f;
        if (i18 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i18, i17);
            System.arraycopy(this.f236654d, 0, bArr, i16, iMin);
            g(iMin);
        }
        int iD = iMin;
        while (iD < i17 && iD != -1) {
            iD = d(bArr, i16, i17, iD, z16);
        }
        if (iD != -1) {
            this.f236653c += iD;
        }
        return iD != -1;
    }

    public void f(int i16) throws InterruptedException, EOFException {
        int iMin = Math.min(this.f236656f, i16);
        g(iMin);
        int iD = iMin;
        while (iD < i16 && iD != -1) {
            iD = d(f236650g, -iD, Math.min(i16, iD + 4096), iD, false);
        }
        if (iD != -1) {
            this.f236653c += iD;
        }
    }

    public final void g(int i16) {
        int i17 = this.f236656f - i16;
        this.f236656f = i17;
        this.f236655e = 0;
        byte[] bArr = this.f236654d;
        byte[] bArr2 = i17 < bArr.length - 524288 ? new byte[65536 + i17] : bArr;
        System.arraycopy(bArr, i16, bArr2, 0, i17);
        this.f236654d = bArr2;
    }
}

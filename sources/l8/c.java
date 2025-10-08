package l8;

import java.io.EOFException;

/* loaded from: classes15.dex */
public final class c implements i {

    /* renamed from: a, reason: collision with root package name */
    public final h f296478a = new h();

    /* renamed from: b, reason: collision with root package name */
    public final long f296479b;

    /* renamed from: c, reason: collision with root package name */
    public final long f296480c;

    /* renamed from: d, reason: collision with root package name */
    public final n f296481d;

    /* renamed from: e, reason: collision with root package name */
    public int f296482e;

    /* renamed from: f, reason: collision with root package name */
    public long f296483f;

    /* renamed from: g, reason: collision with root package name */
    public long f296484g;

    /* renamed from: h, reason: collision with root package name */
    public long f296485h;

    /* renamed from: i, reason: collision with root package name */
    public long f296486i;

    /* renamed from: j, reason: collision with root package name */
    public long f296487j;

    /* renamed from: k, reason: collision with root package name */
    public long f296488k;

    /* renamed from: l, reason: collision with root package name */
    public long f296489l;

    public c(long j16, long j17, n nVar, int i16, long j18) {
        j9.a.a(j16 >= 0 && j17 > j16);
        this.f296481d = nVar;
        this.f296479b = j16;
        this.f296480c = j17;
        if (i16 != j17 - j16) {
            this.f296482e = 0;
        } else {
            this.f296483f = j18;
            this.f296482e = 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    @Override // l8.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(g8.f r20) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l8.c.a(g8.f):long");
    }

    public boolean b(g8.f fVar, long j16) throws InterruptedException, EOFException {
        g8.b bVar;
        int i16;
        long jMin = Math.min(j16 + 3, this.f296480c);
        int i17 = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            int i18 = 0;
            if (((g8.b) fVar).f236653c + i17 > jMin && (i17 = (int) (jMin - ((g8.b) fVar).f236653c)) < 4) {
                return false;
            }
            bVar = (g8.b) fVar;
            bVar.b(bArr, 0, i17, false);
            while (true) {
                i16 = i17 - 3;
                if (i18 < i16) {
                    if (bArr[i18] == 79 && bArr[i18 + 1] == 103 && bArr[i18 + 2] == 103 && bArr[i18 + 3] == 83) {
                        bVar.f(i18);
                        return true;
                    }
                    i18++;
                }
            }
            bVar.f(i16);
        }
    }

    @Override // l8.i
    public g8.m d() {
        if (this.f296483f != 0) {
            return new b(this, null);
        }
        return null;
    }

    @Override // l8.i
    public long e(long j16) {
        int i16 = this.f296482e;
        j9.a.a(i16 == 3 || i16 == 2);
        long j17 = j16 == 0 ? 0L : (this.f296481d.f296526i * j16) / 1000000;
        this.f296485h = j17;
        this.f296482e = 2;
        this.f296486i = this.f296479b;
        this.f296487j = this.f296480c;
        this.f296488k = 0L;
        this.f296489l = this.f296483f;
        return j17;
    }
}

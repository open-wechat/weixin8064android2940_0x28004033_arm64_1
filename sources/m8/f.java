package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes15.dex */
public final class f implements h {

    /* renamed from: a, reason: collision with root package name */
    public final j9.p f303127a;

    /* renamed from: b, reason: collision with root package name */
    public final String f303128b;

    /* renamed from: c, reason: collision with root package name */
    public String f303129c;

    /* renamed from: d, reason: collision with root package name */
    public g8.o f303130d;

    /* renamed from: e, reason: collision with root package name */
    public int f303131e;

    /* renamed from: f, reason: collision with root package name */
    public int f303132f;

    /* renamed from: g, reason: collision with root package name */
    public int f303133g;

    /* renamed from: h, reason: collision with root package name */
    public long f303134h;

    /* renamed from: i, reason: collision with root package name */
    public Format f303135i;

    /* renamed from: j, reason: collision with root package name */
    public int f303136j;

    /* renamed from: k, reason: collision with root package name */
    public long f303137k;

    public f(String str) {
        j9.p pVar = new j9.p(new byte[15]);
        this.f303127a = pVar;
        byte[] bArr = pVar.f278621a;
        bArr[0] = 127;
        bArr[1] = -2;
        bArr[2] = -128;
        bArr[3] = 1;
        this.f303131e = 0;
        this.f303128b = str;
    }

    @Override // m8.h
    public void a(j9.p pVar) {
        while (true) {
            int i16 = pVar.f278623c;
            int i17 = pVar.f278622b;
            if (i16 - i17 <= 0) {
                return;
            }
            int i18 = this.f303131e;
            boolean z16 = false;
            if (i18 == 0) {
                while (true) {
                    if (pVar.f278623c - pVar.f278622b <= 0) {
                        break;
                    }
                    int i19 = this.f303133g << 8;
                    this.f303133g = i19;
                    int iM = i19 | pVar.m();
                    this.f303133g = iM;
                    if (iM == 2147385345) {
                        this.f303133g = 0;
                        z16 = true;
                        break;
                    }
                }
                if (z16) {
                    this.f303132f = 4;
                    this.f303131e = 1;
                }
            } else if (i18 == 1) {
                j9.p pVar2 = this.f303127a;
                byte[] bArr = pVar2.f278621a;
                int iMin = Math.min(i16 - i17, 15 - this.f303132f);
                pVar.b(bArr, this.f303132f, iMin);
                int i26 = this.f303132f + iMin;
                this.f303132f = i26;
                if (i26 == 15) {
                    byte[] bArr2 = pVar2.f278621a;
                    if (this.f303135i == null) {
                        String str = this.f303129c;
                        String str2 = this.f303128b;
                        j9.o oVar = new j9.o(bArr2, bArr2.length);
                        oVar.f(60);
                        int i27 = d8.y.f208826a[oVar.d(6)];
                        int i28 = d8.y.f208827b[oVar.d(4)];
                        int iD = oVar.d(5);
                        int i29 = iD >= 29 ? -1 : (d8.y.f208828c[iD] * 1000) / 2;
                        oVar.f(10);
                        Format formatC = Format.c(str, MimeTypes.AUDIO_DTS, null, i29, -1, i27 + (oVar.d(2) > 0 ? 1 : 0), i28, null, null, 0, str2);
                        this.f303135i = formatC;
                        this.f303130d.a(formatC);
                    }
                    this.f303136j = (((bArr2[5] & 2) << 12) | ((bArr2[6] & 255) << 4) | ((bArr2[7] & 240) >> 4)) + 1;
                    this.f303134h = (int) (((((((bArr2[4] & 1) << 6) | ((r3 & 252) >> 2)) + 1) * 32) * 1000000) / this.f303135i.f25722y);
                    pVar2.w(0);
                    this.f303130d.d(pVar2, 15);
                    this.f303131e = 2;
                }
            } else if (i18 == 2) {
                int iMin2 = Math.min(i16 - i17, this.f303136j - this.f303132f);
                this.f303130d.d(pVar, iMin2);
                int i36 = this.f303132f + iMin2;
                this.f303132f = i36;
                int i37 = this.f303136j;
                if (i36 == i37) {
                    this.f303130d.c(this.f303137k, 1, i37, 0, null);
                    this.f303137k += this.f303134h;
                    this.f303131e = 0;
                }
            }
        }
    }

    @Override // m8.h
    public void b() {
        this.f303131e = 0;
        this.f303132f = 0;
        this.f303133g = 0;
    }

    @Override // m8.h
    public void c() {
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        this.f303137k = j16;
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        g0Var.a();
        g0Var.b();
        this.f303129c = g0Var.f303148e;
        g0Var.b();
        this.f303130d = gVar.k(g0Var.f303147d, 1);
    }
}

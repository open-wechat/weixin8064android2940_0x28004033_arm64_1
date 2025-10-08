package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes15.dex */
public final class b implements h {

    /* renamed from: a, reason: collision with root package name */
    public final j9.o f303066a;

    /* renamed from: b, reason: collision with root package name */
    public final j9.p f303067b;

    /* renamed from: c, reason: collision with root package name */
    public final String f303068c;

    /* renamed from: d, reason: collision with root package name */
    public String f303069d;

    /* renamed from: e, reason: collision with root package name */
    public g8.o f303070e;

    /* renamed from: f, reason: collision with root package name */
    public int f303071f;

    /* renamed from: g, reason: collision with root package name */
    public int f303072g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f303073h;

    /* renamed from: i, reason: collision with root package name */
    public long f303074i;

    /* renamed from: j, reason: collision with root package name */
    public Format f303075j;

    /* renamed from: k, reason: collision with root package name */
    public int f303076k;

    /* renamed from: l, reason: collision with root package name */
    public long f303077l;

    public b(String str) {
        j9.o oVar = new j9.o(new byte[8], 8);
        this.f303066a = oVar;
        this.f303067b = new j9.p(oVar.f278617a);
        this.f303071f = 0;
        this.f303068c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // m8.h
    public void a(j9.p pVar) {
        int i16;
        String str;
        int i17;
        int iD;
        int iD2;
        ?? r26;
        while (true) {
            int i18 = pVar.f278623c;
            int i19 = pVar.f278622b;
            if (i18 - i19 <= 0) {
                return;
            }
            int i26 = this.f303071f;
            j9.p pVar2 = this.f303067b;
            if (i26 == 0) {
                while (true) {
                    if (pVar.f278623c - pVar.f278622b <= 0) {
                        r26 = false;
                        break;
                    }
                    if (this.f303073h) {
                        int iM = pVar.m();
                        if (iM == 119) {
                            this.f303073h = false;
                            r26 = true;
                            break;
                        }
                        this.f303073h = iM == 11;
                    } else {
                        this.f303073h = pVar.m() == 11;
                    }
                }
                if (r26 != false) {
                    this.f303071f = 1;
                    byte[] bArr = pVar2.f278621a;
                    bArr[0] = 11;
                    bArr[1] = 119;
                    this.f303072g = 2;
                }
            } else if (i26 == 1) {
                byte[] bArr2 = pVar2.f278621a;
                int iMin = Math.min(i18 - i19, 8 - this.f303072g);
                pVar.b(bArr2, this.f303072g, iMin);
                int i27 = this.f303072g + iMin;
                this.f303072g = i27;
                if ((i27 == 8) != false) {
                    j9.o oVar = this.f303066a;
                    oVar.e(0);
                    int i28 = (oVar.f278618b * 8) + oVar.f278619c;
                    oVar.f(40);
                    ?? r46 = oVar.d(5) == 16;
                    oVar.e(i28);
                    int[] iArr = d8.a.f208690b;
                    int i29 = 6;
                    if (r46 == true) {
                        oVar.f(21);
                        iD = (oVar.d(11) + 1) * 2;
                        int iD3 = oVar.d(2);
                        if (iD3 == 3) {
                            i16 = d8.a.f208691c[oVar.d(2)];
                        } else {
                            i29 = d8.a.f208689a[oVar.d(2)];
                            i16 = iArr[iD3];
                        }
                        i17 = i29 * 256;
                        iD2 = oVar.d(3);
                        str = MimeTypes.AUDIO_E_AC3;
                    } else {
                        oVar.f(32);
                        int iD4 = oVar.d(2);
                        int iA = d8.a.a(iD4, oVar.d(6));
                        oVar.f(8);
                        int iD5 = oVar.d(3);
                        if ((iD5 & 1) != 0 && iD5 != 1) {
                            oVar.f(2);
                        }
                        if ((iD5 & 4) != 0) {
                            oVar.f(2);
                        }
                        if (iD5 == 2) {
                            oVar.f(2);
                        }
                        i16 = iArr[iD4];
                        str = MimeTypes.AUDIO_AC3;
                        i17 = 1536;
                        iD = iA;
                        iD2 = iD5;
                    }
                    int i36 = (oVar.c() ? 1 : 0) + d8.a.f208692d[iD2];
                    Format format = this.f303075j;
                    if (format == null || i36 != format.f25721x || i16 != format.f25722y || str != format.f25709i) {
                        Format formatC = Format.c(this.f303069d, str, null, -1, -1, i36, i16, null, null, 0, this.f303068c);
                        this.f303075j = formatC;
                        this.f303070e.a(formatC);
                    }
                    this.f303076k = iD;
                    this.f303074i = (i17 * 1000000) / this.f303075j.f25722y;
                    pVar2.w(0);
                    this.f303070e.d(pVar2, 8);
                    this.f303071f = 2;
                }
            } else if (i26 == 2) {
                int iMin2 = Math.min(i18 - i19, this.f303076k - this.f303072g);
                this.f303070e.d(pVar, iMin2);
                int i37 = this.f303072g + iMin2;
                this.f303072g = i37;
                int i38 = this.f303076k;
                if (i37 == i38) {
                    this.f303070e.c(this.f303077l, 1, i38, 0, null);
                    this.f303077l += this.f303074i;
                    this.f303071f = 0;
                }
            }
        }
    }

    @Override // m8.h
    public void b() {
        this.f303071f = 0;
        this.f303072g = 0;
        this.f303073h = false;
    }

    @Override // m8.h
    public void c() {
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        this.f303077l = j16;
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        g0Var.a();
        g0Var.b();
        this.f303069d = g0Var.f303148e;
        g0Var.b();
        this.f303070e = gVar.k(g0Var.f303147d, 1);
    }
}

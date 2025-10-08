package m8;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes15.dex */
public final class d implements h {

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f303102r = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f303103a;

    /* renamed from: d, reason: collision with root package name */
    public final String f303106d;

    /* renamed from: e, reason: collision with root package name */
    public String f303107e;

    /* renamed from: f, reason: collision with root package name */
    public g8.o f303108f;

    /* renamed from: g, reason: collision with root package name */
    public g8.o f303109g;

    /* renamed from: k, reason: collision with root package name */
    public boolean f303113k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f303114l;

    /* renamed from: m, reason: collision with root package name */
    public long f303115m;

    /* renamed from: n, reason: collision with root package name */
    public int f303116n;

    /* renamed from: o, reason: collision with root package name */
    public long f303117o;

    /* renamed from: p, reason: collision with root package name */
    public g8.o f303118p;

    /* renamed from: q, reason: collision with root package name */
    public long f303119q;

    /* renamed from: b, reason: collision with root package name */
    public final j9.o f303104b = new j9.o(new byte[7], 7);

    /* renamed from: c, reason: collision with root package name */
    public final j9.p f303105c = new j9.p(Arrays.copyOf(f303102r, 10));

    /* renamed from: h, reason: collision with root package name */
    public int f303110h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f303111i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f303112j = 256;

    public d(boolean z16, String str) {
        this.f303103a = z16;
        this.f303106d = str;
    }

    @Override // m8.h
    public void a(j9.p pVar) {
        while (true) {
            int i16 = pVar.f278623c;
            int i17 = pVar.f278622b;
            int i18 = i16 - i17;
            if (i18 <= 0) {
                return;
            }
            int i19 = this.f303110h;
            j9.p pVar2 = this.f303105c;
            if (i19 == 0) {
                byte[] bArr = pVar.f278621a;
                while (true) {
                    if (i17 >= i16) {
                        pVar.w(i17);
                        break;
                    }
                    int i26 = i17 + 1;
                    int i27 = bArr[i17] & 255;
                    int i28 = this.f303112j;
                    if (i28 != 512 || i27 < 240 || i27 == 255) {
                        int i29 = i27 | i28;
                        if (i29 == 329) {
                            this.f303112j = 768;
                        } else if (i29 == 511) {
                            this.f303112j = 512;
                        } else if (i29 == 836) {
                            this.f303112j = 1024;
                        } else {
                            if (i29 == 1075) {
                                this.f303110h = 1;
                                this.f303111i = 3;
                                this.f303116n = 0;
                                pVar2.w(0);
                                pVar.w(i26);
                                break;
                            }
                            if (i28 != 256) {
                                this.f303112j = 256;
                                i26--;
                            }
                        }
                        i17 = i26;
                    } else {
                        this.f303113k = (i27 & 1) == 0;
                        this.f303110h = 2;
                        this.f303111i = 0;
                        pVar.w(i26);
                    }
                }
            } else if (i19 != 1) {
                if (i19 == 2) {
                    int i36 = this.f303113k ? 7 : 5;
                    j9.o oVar = this.f303104b;
                    if (f(pVar, oVar.f278617a, i36)) {
                        oVar.e(0);
                        if (this.f303114l) {
                            oVar.f(10);
                        } else {
                            int iD = oVar.d(2) + 1;
                            if (iD != 2) {
                                iD = 2;
                            }
                            int iD2 = oVar.d(4);
                            oVar.f(1);
                            byte[] bArr2 = {(byte) (((iD << 3) & 248) | ((iD2 >> 1) & 7)), (byte) (((iD2 << 7) & 128) | ((oVar.d(3) << 3) & 120))};
                            Pair pairB = j9.e.b(bArr2);
                            Format formatC = Format.c(this.f303107e, "audio/mp4a-latm", null, -1, -1, ((Integer) pairB.second).intValue(), ((Integer) pairB.first).intValue(), Collections.singletonList(bArr2), null, 0, this.f303106d);
                            this.f303115m = 1024000000 / formatC.f25722y;
                            this.f303108f.a(formatC);
                            this.f303114l = true;
                        }
                        oVar.f(4);
                        int iD3 = (oVar.d(13) - 2) - 5;
                        if (this.f303113k) {
                            iD3 -= 2;
                        }
                        g8.o oVar2 = this.f303108f;
                        long j16 = this.f303115m;
                        this.f303110h = 3;
                        this.f303111i = 0;
                        this.f303118p = oVar2;
                        this.f303119q = j16;
                        this.f303116n = iD3;
                    }
                } else if (i19 == 3) {
                    int iMin = Math.min(i18, this.f303116n - this.f303111i);
                    this.f303118p.d(pVar, iMin);
                    int i37 = this.f303111i + iMin;
                    this.f303111i = i37;
                    int i38 = this.f303116n;
                    if (i37 == i38) {
                        this.f303118p.c(this.f303117o, 1, i38, 0, null);
                        this.f303117o += this.f303119q;
                        this.f303110h = 0;
                        this.f303111i = 0;
                        this.f303112j = 256;
                    }
                }
            } else if (f(pVar, pVar2.f278621a, 10)) {
                this.f303109g.d(pVar2, 10);
                pVar2.w(6);
                g8.o oVar3 = this.f303109g;
                int iL = pVar2.l() + 10;
                this.f303110h = 3;
                this.f303111i = 10;
                this.f303118p = oVar3;
                this.f303119q = 0L;
                this.f303116n = iL;
            }
        }
    }

    @Override // m8.h
    public void b() {
        this.f303110h = 0;
        this.f303111i = 0;
        this.f303112j = 256;
    }

    @Override // m8.h
    public void c() {
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        this.f303117o = j16;
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        g0Var.a();
        g0Var.b();
        this.f303107e = g0Var.f303148e;
        g0Var.b();
        this.f303108f = gVar.k(g0Var.f303147d, 1);
        if (!this.f303103a) {
            this.f303109g = new g8.d();
            return;
        }
        g0Var.a();
        g0Var.b();
        g8.o oVarK = gVar.k(g0Var.f303147d, 4);
        this.f303109g = oVarK;
        g0Var.b();
        oVarK.a(Format.f(g0Var.f303148e, MimeTypes.APPLICATION_ID3, null, -1, null));
    }

    public final boolean f(j9.p pVar, byte[] bArr, int i16) {
        int iMin = Math.min(pVar.f278623c - pVar.f278622b, i16 - this.f303111i);
        pVar.b(bArr, this.f303111i, iMin);
        int i17 = this.f303111i + iMin;
        this.f303111i = i17;
        return i17 == i16;
    }
}

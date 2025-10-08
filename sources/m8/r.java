package m8;

import com.google.android.exoplayer2.Format;

/* loaded from: classes15.dex */
public final class r implements h {

    /* renamed from: a, reason: collision with root package name */
    public final j9.p f303249a;

    /* renamed from: b, reason: collision with root package name */
    public final g8.j f303250b;

    /* renamed from: c, reason: collision with root package name */
    public final String f303251c;

    /* renamed from: d, reason: collision with root package name */
    public String f303252d;

    /* renamed from: e, reason: collision with root package name */
    public g8.o f303253e;

    /* renamed from: f, reason: collision with root package name */
    public int f303254f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f303255g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f303256h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f303257i;

    /* renamed from: j, reason: collision with root package name */
    public long f303258j;

    /* renamed from: k, reason: collision with root package name */
    public int f303259k;

    /* renamed from: l, reason: collision with root package name */
    public long f303260l;

    public r(String str) {
        j9.p pVar = new j9.p(4);
        this.f303249a = pVar;
        pVar.f278621a[0] = -1;
        this.f303250b = new g8.j();
        this.f303251c = str;
    }

    @Override // m8.h
    public void a(j9.p pVar) {
        while (true) {
            int i16 = pVar.f278623c;
            int i17 = pVar.f278622b;
            if (i16 - i17 <= 0) {
                return;
            }
            int i18 = this.f303254f;
            j9.p pVar2 = this.f303249a;
            if (i18 == 0) {
                byte[] bArr = pVar.f278621a;
                while (true) {
                    if (i17 >= i16) {
                        pVar.w(i16);
                        break;
                    }
                    byte b16 = bArr[i17];
                    boolean z16 = (b16 & 255) == 255;
                    boolean z17 = this.f303257i && (b16 & 224) == 224;
                    this.f303257i = z16;
                    if (z17) {
                        pVar.w(i17 + 1);
                        this.f303257i = false;
                        pVar2.f278621a[1] = bArr[i17];
                        this.f303255g = 2;
                        this.f303254f = 1;
                        break;
                    }
                    i17++;
                }
            } else if (i18 == 1) {
                int iMin = Math.min(i16 - i17, 4 - this.f303255g);
                pVar.b(pVar2.f278621a, this.f303255g, iMin);
                int i19 = this.f303255g + iMin;
                this.f303255g = i19;
                if (i19 >= 4) {
                    pVar2.w(0);
                    int iC = pVar2.c();
                    g8.j jVar = this.f303250b;
                    if (g8.j.b(iC, jVar)) {
                        this.f303259k = jVar.f236670c;
                        if (!this.f303256h) {
                            int i26 = jVar.f236671d;
                            this.f303258j = (jVar.f236674g * 1000000) / i26;
                            this.f303253e.a(Format.c(this.f303252d, jVar.f236669b, null, -1, 4096, jVar.f236672e, i26, null, null, 0, this.f303251c));
                            this.f303256h = true;
                        }
                        pVar2.w(0);
                        this.f303253e.d(pVar2, 4);
                        this.f303254f = 2;
                    } else {
                        this.f303255g = 0;
                        this.f303254f = 1;
                    }
                }
            } else if (i18 == 2) {
                int iMin2 = Math.min(i16 - i17, this.f303259k - this.f303255g);
                this.f303253e.d(pVar, iMin2);
                int i27 = this.f303255g + iMin2;
                this.f303255g = i27;
                int i28 = this.f303259k;
                if (i27 >= i28) {
                    this.f303253e.c(this.f303260l, 1, i28, 0, null);
                    this.f303260l += this.f303258j;
                    this.f303255g = 0;
                    this.f303254f = 0;
                }
            }
        }
    }

    @Override // m8.h
    public void b() {
        this.f303254f = 0;
        this.f303255g = 0;
        this.f303257i = false;
    }

    @Override // m8.h
    public void c() {
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        this.f303260l = j16;
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        g0Var.a();
        g0Var.b();
        this.f303252d = g0Var.f303148e;
        g0Var.b();
        this.f303253e = gVar.k(g0Var.f303147d, 1);
    }
}

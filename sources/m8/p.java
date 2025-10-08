package m8;

/* loaded from: classes15.dex */
public final class p implements h {

    /* renamed from: a, reason: collision with root package name */
    public final y f303229a;

    /* renamed from: b, reason: collision with root package name */
    public String f303230b;

    /* renamed from: c, reason: collision with root package name */
    public g8.o f303231c;

    /* renamed from: d, reason: collision with root package name */
    public o f303232d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f303233e;

    /* renamed from: l, reason: collision with root package name */
    public long f303240l;

    /* renamed from: m, reason: collision with root package name */
    public long f303241m;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f303234f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    public final s f303235g = new s(32, 128);

    /* renamed from: h, reason: collision with root package name */
    public final s f303236h = new s(33, 128);

    /* renamed from: i, reason: collision with root package name */
    public final s f303237i = new s(34, 128);

    /* renamed from: j, reason: collision with root package name */
    public final s f303238j = new s(39, 128);

    /* renamed from: k, reason: collision with root package name */
    public final s f303239k = new s(40, 128);

    /* renamed from: n, reason: collision with root package name */
    public final j9.p f303242n = new j9.p();

    public p(y yVar) {
        this.f303229a = yVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03a2  */
    @Override // m8.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(j9.p r43) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m8.p.a(j9.p):void");
    }

    @Override // m8.h
    public void b() {
        j9.n.a(this.f303234f);
        this.f303235g.c();
        this.f303236h.c();
        this.f303237i.c();
        this.f303238j.c();
        this.f303239k.c();
        o oVar = this.f303232d;
        oVar.f303221f = false;
        oVar.f303222g = false;
        oVar.f303223h = false;
        oVar.f303224i = false;
        oVar.f303225j = false;
        this.f303240l = 0L;
    }

    @Override // m8.h
    public void c() {
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        this.f303241m = j16;
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        g0Var.a();
        g0Var.b();
        this.f303230b = g0Var.f303148e;
        g0Var.b();
        g8.o oVarK = gVar.k(g0Var.f303147d, 2);
        this.f303231c = oVarK;
        this.f303232d = new o(oVarK);
        this.f303229a.a(gVar, g0Var);
    }

    public final void f(byte[] bArr, int i16, int i17) {
        if (this.f303233e) {
            o oVar = this.f303232d;
            if (oVar.f303221f) {
                int i18 = oVar.f303219d;
                int i19 = (i16 + 2) - i18;
                if (i19 < i17) {
                    oVar.f303222g = (bArr[i19] & 128) != 0;
                    oVar.f303221f = false;
                } else {
                    oVar.f303219d = i18 + (i17 - i16);
                }
            }
        } else {
            this.f303235g.a(bArr, i16, i17);
            this.f303236h.a(bArr, i16, i17);
            this.f303237i.a(bArr, i16, i17);
        }
        this.f303238j.a(bArr, i16, i17);
        this.f303239k.a(bArr, i16, i17);
    }
}

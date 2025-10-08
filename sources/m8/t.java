package m8;

/* loaded from: classes15.dex */
public final class t implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final h f303266a;

    /* renamed from: b, reason: collision with root package name */
    public final j9.o f303267b = new j9.o(new byte[10], 10);

    /* renamed from: c, reason: collision with root package name */
    public int f303268c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f303269d;

    /* renamed from: e, reason: collision with root package name */
    public j9.a0 f303270e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f303271f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f303272g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f303273h;

    /* renamed from: i, reason: collision with root package name */
    public int f303274i;

    /* renamed from: j, reason: collision with root package name */
    public int f303275j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f303276k;

    /* renamed from: l, reason: collision with root package name */
    public long f303277l;

    public t(h hVar) {
        this.f303266a = hVar;
    }

    @Override // m8.h0
    public final void a(j9.p pVar, boolean z16) {
        boolean z17;
        h hVar = this.f303266a;
        if (z16) {
            if (this.f303268c == 3) {
                hVar.c();
            }
            this.f303268c = 1;
            this.f303269d = 0;
        }
        while (true) {
            int i16 = pVar.f278623c;
            int i17 = pVar.f278622b;
            int i18 = i16 - i17;
            if (i18 <= 0) {
                return;
            }
            int i19 = this.f303268c;
            if (i19 != 0) {
                j9.o oVar = this.f303267b;
                if (i19 != 1) {
                    if (i19 == 2) {
                        if (d(pVar, oVar.f278617a, Math.min(10, this.f303274i)) && d(pVar, null, this.f303274i)) {
                            oVar.e(0);
                            this.f303277l = -9223372036854775807L;
                            if (this.f303271f) {
                                oVar.f(4);
                                oVar.f(1);
                                oVar.f(1);
                                long jD = (oVar.d(3) << 30) | (oVar.d(15) << 15) | oVar.d(15);
                                oVar.f(1);
                                if (!this.f303273h && this.f303272g) {
                                    oVar.f(4);
                                    oVar.f(1);
                                    oVar.f(1);
                                    oVar.f(1);
                                    this.f303270e.b(oVar.d(15) | (oVar.d(3) << 30) | (oVar.d(15) << 15));
                                    this.f303273h = true;
                                }
                                this.f303277l = this.f303270e.b(jD);
                            }
                            hVar.d(this.f303277l, this.f303276k);
                            this.f303268c = 3;
                            this.f303269d = 0;
                        }
                    } else if (i19 == 3) {
                        int i26 = this.f303275j;
                        int i27 = i26 == -1 ? 0 : i18 - i26;
                        if (i27 > 0) {
                            i18 -= i27;
                            pVar.v(i17 + i18);
                        }
                        hVar.a(pVar);
                        int i28 = this.f303275j;
                        if (i28 != -1) {
                            int i29 = i28 - i18;
                            this.f303275j = i29;
                            if (i29 == 0) {
                                hVar.c();
                                this.f303268c = 1;
                                this.f303269d = 0;
                            }
                        }
                    }
                } else if (d(pVar, oVar.f278617a, 9)) {
                    oVar.e(0);
                    if (oVar.d(24) != 1) {
                        this.f303275j = -1;
                        z17 = false;
                    } else {
                        oVar.f(8);
                        int iD = oVar.d(16);
                        oVar.f(5);
                        this.f303276k = oVar.c();
                        oVar.f(2);
                        this.f303271f = oVar.c();
                        this.f303272g = oVar.c();
                        oVar.f(6);
                        int iD2 = oVar.d(8);
                        this.f303274i = iD2;
                        if (iD == 0) {
                            this.f303275j = -1;
                        } else {
                            this.f303275j = ((iD + 6) - 9) - iD2;
                        }
                        z17 = true;
                    }
                    this.f303268c = z17 ? 2 : 0;
                    this.f303269d = 0;
                }
            } else {
                pVar.x(i18);
            }
        }
    }

    @Override // m8.h0
    public final void b() {
        this.f303268c = 0;
        this.f303269d = 0;
        this.f303273h = false;
        this.f303266a.b();
    }

    @Override // m8.h0
    public void c(j9.a0 a0Var, g8.g gVar, g0 g0Var) {
        this.f303270e = a0Var;
        this.f303266a.e(gVar, g0Var);
    }

    public final boolean d(j9.p pVar, byte[] bArr, int i16) {
        int iMin = Math.min(pVar.f278623c - pVar.f278622b, i16 - this.f303269d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            pVar.x(iMin);
        } else {
            pVar.b(bArr, this.f303269d, iMin);
        }
        int i17 = this.f303269d + iMin;
        this.f303269d = i17;
        return i17 == i16;
    }
}

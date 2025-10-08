package m8;

/* loaded from: classes15.dex */
public final class x implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final w f303292a;

    /* renamed from: b, reason: collision with root package name */
    public final j9.p f303293b = new j9.p(32);

    /* renamed from: c, reason: collision with root package name */
    public int f303294c;

    /* renamed from: d, reason: collision with root package name */
    public int f303295d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f303296e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f303297f;

    public x(w wVar) {
        this.f303292a = wVar;
    }

    @Override // m8.h0
    public void a(j9.p pVar, boolean z16) {
        int iM = z16 ? pVar.f278622b + pVar.m() : -1;
        if (this.f303297f) {
            if (!z16) {
                return;
            }
            this.f303297f = false;
            pVar.w(iM);
            this.f303295d = 0;
        }
        while (true) {
            int i16 = pVar.f278623c;
            int i17 = pVar.f278622b;
            if (i16 - i17 <= 0) {
                return;
            }
            int i18 = this.f303295d;
            j9.p pVar2 = this.f303293b;
            if (i18 < 3) {
                if (i18 == 0) {
                    int iM2 = pVar.m();
                    pVar.w(pVar.f278622b - 1);
                    if (iM2 == 255) {
                        this.f303297f = true;
                        return;
                    }
                }
                int iMin = Math.min(pVar.f278623c - pVar.f278622b, 3 - this.f303295d);
                pVar.b(pVar2.f278621a, this.f303295d, iMin);
                int i19 = this.f303295d + iMin;
                this.f303295d = i19;
                if (i19 == 3) {
                    pVar2.t(3);
                    pVar2.x(1);
                    int iM3 = pVar2.m();
                    int iM4 = pVar2.m();
                    this.f303296e = (iM3 & 128) != 0;
                    this.f303294c = (((iM3 & 15) << 8) | iM4) + 3;
                    int iA = pVar2.a();
                    int i26 = this.f303294c;
                    if (iA < i26) {
                        byte[] bArr = pVar2.f278621a;
                        pVar2.t(Math.min(4098, Math.max(i26, bArr.length * 2)));
                        System.arraycopy(bArr, 0, pVar2.f278621a, 0, 3);
                    }
                }
            } else {
                int iMin2 = Math.min(i16 - i17, this.f303294c - i18);
                pVar.b(pVar2.f278621a, this.f303295d, iMin2);
                int i27 = this.f303295d + iMin2;
                this.f303295d = i27;
                int i28 = this.f303294c;
                if (i27 != i28) {
                    continue;
                } else {
                    if (this.f303296e) {
                        byte[] bArr2 = pVar2.f278621a;
                        int i29 = j9.d0.f278579a;
                        int i36 = -1;
                        for (int i37 = 0; i37 < i28; i37++) {
                            i36 = j9.d0.f278585g[((i36 >>> 24) ^ (bArr2[i37] & 255)) & 255] ^ (i36 << 8);
                        }
                        if (i36 != 0) {
                            this.f303297f = true;
                            return;
                        }
                        pVar2.t(this.f303294c - 4);
                    } else {
                        pVar2.t(i28);
                    }
                    this.f303292a.a(pVar2);
                    this.f303295d = 0;
                }
            }
        }
    }

    @Override // m8.h0
    public void b() {
        this.f303297f = true;
    }

    @Override // m8.h0
    public void c(j9.a0 a0Var, g8.g gVar, g0 g0Var) {
        this.f303292a.c(a0Var, gVar, g0Var);
        this.f303297f = true;
    }
}

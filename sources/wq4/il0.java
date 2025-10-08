package wq4;

/* loaded from: classes7.dex */
public class il0 extends com.tencent.mm.protobuf.f {
    public boolean A;
    public String C;
    public String E;

    /* renamed from: d, reason: collision with root package name */
    public double f401687d;

    /* renamed from: f, reason: collision with root package name */
    public double f401689f;

    /* renamed from: h, reason: collision with root package name */
    public int f401691h;

    /* renamed from: m, reason: collision with root package name */
    public String f401693m;

    /* renamed from: o, reason: collision with root package name */
    public String f401695o;

    /* renamed from: q, reason: collision with root package name */
    public String f401697q;

    /* renamed from: s, reason: collision with root package name */
    public String f401699s;

    /* renamed from: u, reason: collision with root package name */
    public String f401701u;

    /* renamed from: w, reason: collision with root package name */
    public String f401703w;

    /* renamed from: y, reason: collision with root package name */
    public float f401705y;

    /* renamed from: e, reason: collision with root package name */
    public boolean f401688e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f401690g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f401692i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f401694n = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f401696p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f401698r = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f401700t = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f401702v = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f401704x = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f401706z = false;
    public boolean B = false;
    public boolean D = false;
    public boolean F = false;

    public final il0 A(String str) {
        this.f401699s = str;
        this.f401700t = true;
        return this;
    }

    public final il0 B(String str) {
        this.f401703w = str;
        this.f401704x = true;
        return this;
    }

    public final il0 C(float f16) {
        this.f401705y = f16;
        this.f401706z = true;
        return this;
    }

    public final il0 D(String str) {
        this.f401697q = str;
        this.f401698r = true;
        return this;
    }

    public final il0 E(String str) {
        this.f401695o = str;
        this.f401696p = true;
        return this;
    }

    public final il0 G(int i16) {
        this.f401691h = i16;
        this.f401692i = true;
        return this;
    }

    public final String b() {
        return this.C;
    }

    public final String c() {
        return this.E;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof il0)) {
            return false;
        }
        il0 il0Var = (il0) fVar;
        return oy0.f.a(Double.valueOf(this.f401687d), Double.valueOf(il0Var.f401687d)) && oy0.f.a(Double.valueOf(this.f401689f), Double.valueOf(il0Var.f401689f)) && oy0.f.a(Integer.valueOf(this.f401691h), Integer.valueOf(il0Var.f401691h)) && oy0.f.a(this.f401693m, il0Var.f401693m) && oy0.f.a(this.f401695o, il0Var.f401695o) && oy0.f.a(this.f401697q, il0Var.f401697q) && oy0.f.a(this.f401699s, il0Var.f401699s) && oy0.f.a(this.f401701u, il0Var.f401701u) && oy0.f.a(this.f401703w, il0Var.f401703w) && oy0.f.a(Float.valueOf(this.f401705y), Float.valueOf(il0Var.f401705y)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(il0Var.A)) && oy0.f.a(this.C, il0Var.C) && oy0.f.a(this.E, il0Var.E);
    }

    public final boolean d() {
        return this.A;
    }

    public final String e() {
        return this.f401693m;
    }

    public final double f() {
        return this.f401689f;
    }

    public final double g() {
        return this.f401687d;
    }

    public final String i() {
        return this.f401701u;
    }

    public final String j() {
        return this.f401699s;
    }

    public final String k() {
        return this.f401703w;
    }

    public final float m() {
        return this.f401705y;
    }

    public final String o() {
        return this.f401697q;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f401688e) {
                aVar.c(1, this.f401687d);
            }
            if (this.f401690g) {
                aVar.c(2, this.f401689f);
            }
            if (this.f401692i) {
                aVar.e(3, this.f401691h);
            }
            String str = this.f401693m;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f401695o;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f401697q;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f401699s;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f401701u;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f401703w;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            if (this.f401706z) {
                aVar.d(10, this.f401705y);
            }
            if (this.B) {
                aVar.a(11, this.A);
            }
            String str7 = this.C;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            String str8 = this.E;
            if (str8 == null) {
                return 0;
            }
            aVar.j(13, str8);
            return 0;
        }
        if (i16 == 1) {
            int iC = this.f401688e ? gl5.a.c(1, this.f401687d) + 0 : 0;
            if (this.f401690g) {
                iC += gl5.a.c(2, this.f401689f);
            }
            if (this.f401692i) {
                iC += gl5.a.e(3, this.f401691h);
            }
            String str9 = this.f401693m;
            if (str9 != null) {
                iC += gl5.a.j(4, str9);
            }
            String str10 = this.f401695o;
            if (str10 != null) {
                iC += gl5.a.j(5, str10);
            }
            String str11 = this.f401697q;
            if (str11 != null) {
                iC += gl5.a.j(6, str11);
            }
            String str12 = this.f401699s;
            if (str12 != null) {
                iC += gl5.a.j(7, str12);
            }
            String str13 = this.f401701u;
            if (str13 != null) {
                iC += gl5.a.j(8, str13);
            }
            String str14 = this.f401703w;
            if (str14 != null) {
                iC += gl5.a.j(9, str14);
            }
            if (this.f401706z) {
                iC += gl5.a.d(10, this.f401705y);
            }
            if (this.B) {
                iC += gl5.a.a(11, this.A);
            }
            String str15 = this.C;
            if (str15 != null) {
                iC += gl5.a.j(12, str15);
            }
            String str16 = this.E;
            return str16 != null ? iC + gl5.a.j(13, str16) : iC;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        il0 il0Var = (il0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                il0Var.f401687d = aVar3.e(iIntValue);
                il0Var.f401688e = true;
                return 0;
            case 2:
                il0Var.f401689f = aVar3.e(iIntValue);
                il0Var.f401690g = true;
                return 0;
            case 3:
                il0Var.f401691h = aVar3.g(iIntValue);
                il0Var.f401692i = true;
                return 0;
            case 4:
                il0Var.f401693m = aVar3.k(iIntValue);
                il0Var.f401694n = true;
                return 0;
            case 5:
                il0Var.f401695o = aVar3.k(iIntValue);
                il0Var.f401696p = true;
                return 0;
            case 6:
                il0Var.f401697q = aVar3.k(iIntValue);
                il0Var.f401698r = true;
                return 0;
            case 7:
                il0Var.f401699s = aVar3.k(iIntValue);
                il0Var.f401700t = true;
                return 0;
            case 8:
                il0Var.f401701u = aVar3.k(iIntValue);
                il0Var.f401702v = true;
                return 0;
            case 9:
                il0Var.f401703w = aVar3.k(iIntValue);
                il0Var.f401704x = true;
                return 0;
            case 10:
                il0Var.f401705y = aVar3.f(iIntValue);
                il0Var.f401706z = true;
                return 0;
            case 11:
                il0Var.A = aVar3.c(iIntValue);
                il0Var.B = true;
                return 0;
            case 12:
                il0Var.C = aVar3.k(iIntValue);
                il0Var.D = true;
                return 0;
            case 13:
                il0Var.E = aVar3.k(iIntValue);
                il0Var.F = true;
                return 0;
            default:
                return -1;
        }
    }

    public final String p() {
        return this.f401695o;
    }

    public final int r() {
        return this.f401691h;
    }

    public final il0 s(String str) {
        this.C = str;
        this.D = true;
        return this;
    }

    public final il0 t(String str) {
        this.E = str;
        this.F = true;
        return this;
    }

    public final il0 u(boolean z16) {
        this.A = z16;
        this.B = true;
        return this;
    }

    public final il0 w(String str) {
        this.f401693m = str;
        this.f401694n = true;
        return this;
    }

    public final il0 x(double d16) {
        this.f401689f = d16;
        this.f401690g = true;
        return this;
    }

    public final il0 y(double d16) {
        this.f401687d = d16;
        this.f401688e = true;
        return this;
    }

    public final il0 z(String str) {
        this.f401701u = str;
        this.f401702v = true;
        return this;
    }
}

package wq4;

/* loaded from: classes7.dex */
public class bl0 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;
    public String D;

    /* renamed from: d, reason: collision with root package name */
    public int f395662d;

    /* renamed from: f, reason: collision with root package name */
    public String f395664f;

    /* renamed from: h, reason: collision with root package name */
    public String f395666h;

    /* renamed from: m, reason: collision with root package name */
    public String f395668m;

    /* renamed from: o, reason: collision with root package name */
    public String f395670o;

    /* renamed from: q, reason: collision with root package name */
    public long f395672q;

    /* renamed from: s, reason: collision with root package name */
    public String f395674s;

    /* renamed from: u, reason: collision with root package name */
    public String f395676u;

    /* renamed from: w, reason: collision with root package name */
    public String f395678w;

    /* renamed from: y, reason: collision with root package name */
    public String f395680y;

    /* renamed from: e, reason: collision with root package name */
    public boolean f395663e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f395665g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f395667i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f395669n = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f395671p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f395673r = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f395675t = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f395677v = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f395679x = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f395681z = false;
    public boolean C = false;
    public boolean E = false;

    public final String b() {
        return this.B;
    }

    public final String c() {
        return this.f395664f;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bl0)) {
            return false;
        }
        bl0 bl0Var = (bl0) fVar;
        return oy0.f.a(Integer.valueOf(this.f395662d), Integer.valueOf(bl0Var.f395662d)) && oy0.f.a(this.f395664f, bl0Var.f395664f) && oy0.f.a(this.f395666h, bl0Var.f395666h) && oy0.f.a(this.f395668m, bl0Var.f395668m) && oy0.f.a(this.f395670o, bl0Var.f395670o) && oy0.f.a(Long.valueOf(this.f395672q), Long.valueOf(bl0Var.f395672q)) && oy0.f.a(this.f395674s, bl0Var.f395674s) && oy0.f.a(this.f395676u, bl0Var.f395676u) && oy0.f.a(this.f395678w, bl0Var.f395678w) && oy0.f.a(this.f395680y, bl0Var.f395680y) && oy0.f.a(this.A, bl0Var.A) && oy0.f.a(this.B, bl0Var.B) && oy0.f.a(this.D, bl0Var.D);
    }

    public final String d() {
        return this.D;
    }

    public final String e() {
        return this.f395670o;
    }

    public final bl0 f(String str) {
        this.f395678w = str;
        this.f395679x = true;
        return this;
    }

    public final bl0 g(String str) {
        this.B = str;
        this.C = true;
        return this;
    }

    public final String getAppId() {
        return this.f395678w;
    }

    public final String getLink() {
        return this.f395680y;
    }

    public final bl0 i(String str) {
        this.f395664f = str;
        this.f395665g = true;
        return this;
    }

    public final bl0 j(String str) {
        this.f395680y = str;
        this.f395681z = true;
        return this;
    }

    public final bl0 k(String str) {
        this.f395670o = str;
        this.f395671p = true;
        return this;
    }

    public final bl0 m(int i16) {
        this.f395662d = i16;
        this.f395663e = true;
        return this;
    }

    public final bl0 o(String str) {
        this.f395666h = str;
        this.f395667i = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f395663e) {
                aVar.e(1, this.f395662d);
            }
            String str = this.f395664f;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395666h;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395668m;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f395670o;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            if (this.f395673r) {
                aVar.h(6, this.f395672q);
            }
            String str5 = this.f395674s;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f395676u;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f395678w;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f395680y;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.A;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.B;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.D;
            if (str11 == null) {
                return 0;
            }
            aVar.j(13, str11);
            return 0;
        }
        if (i16 == 1) {
            int iE = this.f395663e ? 0 + gl5.a.e(1, this.f395662d) : 0;
            String str12 = this.f395664f;
            if (str12 != null) {
                iE += gl5.a.j(2, str12);
            }
            String str13 = this.f395666h;
            if (str13 != null) {
                iE += gl5.a.j(3, str13);
            }
            String str14 = this.f395668m;
            if (str14 != null) {
                iE += gl5.a.j(4, str14);
            }
            String str15 = this.f395670o;
            if (str15 != null) {
                iE += gl5.a.j(5, str15);
            }
            if (this.f395673r) {
                iE += gl5.a.h(6, this.f395672q);
            }
            String str16 = this.f395674s;
            if (str16 != null) {
                iE += gl5.a.j(7, str16);
            }
            String str17 = this.f395676u;
            if (str17 != null) {
                iE += gl5.a.j(8, str17);
            }
            String str18 = this.f395678w;
            if (str18 != null) {
                iE += gl5.a.j(9, str18);
            }
            String str19 = this.f395680y;
            if (str19 != null) {
                iE += gl5.a.j(10, str19);
            }
            String str20 = this.A;
            if (str20 != null) {
                iE += gl5.a.j(11, str20);
            }
            String str21 = this.B;
            if (str21 != null) {
                iE += gl5.a.j(12, str21);
            }
            String str22 = this.D;
            return str22 != null ? iE + gl5.a.j(13, str22) : iE;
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
        bl0 bl0Var = (bl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bl0Var.f395662d = aVar3.g(iIntValue);
                bl0Var.f395663e = true;
                return 0;
            case 2:
                bl0Var.f395664f = aVar3.k(iIntValue);
                bl0Var.f395665g = true;
                return 0;
            case 3:
                bl0Var.f395666h = aVar3.k(iIntValue);
                bl0Var.f395667i = true;
                return 0;
            case 4:
                bl0Var.f395668m = aVar3.k(iIntValue);
                bl0Var.f395669n = true;
                return 0;
            case 5:
                bl0Var.f395670o = aVar3.k(iIntValue);
                bl0Var.f395671p = true;
                return 0;
            case 6:
                bl0Var.f395672q = aVar3.i(iIntValue);
                bl0Var.f395673r = true;
                return 0;
            case 7:
                bl0Var.f395674s = aVar3.k(iIntValue);
                bl0Var.f395675t = true;
                return 0;
            case 8:
                bl0Var.f395676u = aVar3.k(iIntValue);
                bl0Var.f395677v = true;
                return 0;
            case 9:
                bl0Var.f395678w = aVar3.k(iIntValue);
                bl0Var.f395679x = true;
                return 0;
            case 10:
                bl0Var.f395680y = aVar3.k(iIntValue);
                bl0Var.f395681z = true;
                return 0;
            case 11:
                bl0Var.A = aVar3.k(iIntValue);
                return 0;
            case 12:
                bl0Var.B = aVar3.k(iIntValue);
                bl0Var.C = true;
                return 0;
            case 13:
                bl0Var.D = aVar3.k(iIntValue);
                bl0Var.E = true;
                return 0;
            default:
                return -1;
        }
    }
}

package wq4;

/* loaded from: classes7.dex */
public class bm0 extends com.tencent.mm.protobuf.f {
    public String A;
    public String B;

    /* renamed from: d, reason: collision with root package name */
    public int f395703d;

    /* renamed from: f, reason: collision with root package name */
    public String f395705f;

    /* renamed from: h, reason: collision with root package name */
    public String f395707h;

    /* renamed from: m, reason: collision with root package name */
    public String f395709m;

    /* renamed from: o, reason: collision with root package name */
    public String f395711o;

    /* renamed from: q, reason: collision with root package name */
    public long f395713q;

    /* renamed from: s, reason: collision with root package name */
    public String f395715s;

    /* renamed from: u, reason: collision with root package name */
    public String f395717u;

    /* renamed from: w, reason: collision with root package name */
    public String f395719w;

    /* renamed from: y, reason: collision with root package name */
    public String f395721y;

    /* renamed from: e, reason: collision with root package name */
    public boolean f395704e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f395706g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f395708i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f395710n = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f395712p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f395714r = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f395716t = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f395718v = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f395720x = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f395722z = false;
    public boolean C = false;

    public final bm0 b(String str) {
        this.f395719w = str;
        this.f395720x = true;
        return this;
    }

    public final bm0 c(long j16) {
        this.f395713q = j16;
        this.f395714r = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bm0)) {
            return false;
        }
        bm0 bm0Var = (bm0) fVar;
        return oy0.f.a(Integer.valueOf(this.f395703d), Integer.valueOf(bm0Var.f395703d)) && oy0.f.a(this.f395705f, bm0Var.f395705f) && oy0.f.a(this.f395707h, bm0Var.f395707h) && oy0.f.a(this.f395709m, bm0Var.f395709m) && oy0.f.a(this.f395711o, bm0Var.f395711o) && oy0.f.a(Long.valueOf(this.f395713q), Long.valueOf(bm0Var.f395713q)) && oy0.f.a(this.f395715s, bm0Var.f395715s) && oy0.f.a(this.f395717u, bm0Var.f395717u) && oy0.f.a(this.f395719w, bm0Var.f395719w) && oy0.f.a(this.f395721y, bm0Var.f395721y) && oy0.f.a(this.A, bm0Var.A) && oy0.f.a(this.B, bm0Var.B);
    }

    public final bm0 d(String str) {
        this.f395717u = str;
        this.f395718v = true;
        return this;
    }

    public final bm0 e(String str) {
        this.f395705f = str;
        this.f395706g = true;
        return this;
    }

    public final bm0 f(String str) {
        this.f395721y = str;
        this.f395722z = true;
        return this;
    }

    public final bm0 g(int i16) {
        this.f395703d = i16;
        this.f395704e = true;
        return this;
    }

    public final bm0 i(String str) {
        this.f395709m = str;
        this.f395710n = true;
        return this;
    }

    public final bm0 j(String str) {
        this.f395707h = str;
        this.f395708i = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.f395704e) {
                aVar.e(1, this.f395703d);
            }
            String str = this.f395705f;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395707h;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395709m;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f395711o;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            if (this.f395714r) {
                aVar.h(6, this.f395713q);
            }
            String str5 = this.f395715s;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f395717u;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f395719w;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f395721y;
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
            return 0;
        }
        if (i16 == 1) {
            int iE = this.f395704e ? 0 + gl5.a.e(1, this.f395703d) : 0;
            String str11 = this.f395705f;
            if (str11 != null) {
                iE += gl5.a.j(2, str11);
            }
            String str12 = this.f395707h;
            if (str12 != null) {
                iE += gl5.a.j(3, str12);
            }
            String str13 = this.f395709m;
            if (str13 != null) {
                iE += gl5.a.j(4, str13);
            }
            String str14 = this.f395711o;
            if (str14 != null) {
                iE += gl5.a.j(5, str14);
            }
            if (this.f395714r) {
                iE += gl5.a.h(6, this.f395713q);
            }
            String str15 = this.f395715s;
            if (str15 != null) {
                iE += gl5.a.j(7, str15);
            }
            String str16 = this.f395717u;
            if (str16 != null) {
                iE += gl5.a.j(8, str16);
            }
            String str17 = this.f395719w;
            if (str17 != null) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f395721y;
            if (str18 != null) {
                iE += gl5.a.j(10, str18);
            }
            String str19 = this.A;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.B;
            return str20 != null ? iE + gl5.a.j(12, str20) : iE;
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
        bm0 bm0Var = (bm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bm0Var.f395703d = aVar3.g(iIntValue);
                bm0Var.f395704e = true;
                return 0;
            case 2:
                bm0Var.f395705f = aVar3.k(iIntValue);
                bm0Var.f395706g = true;
                return 0;
            case 3:
                bm0Var.f395707h = aVar3.k(iIntValue);
                bm0Var.f395708i = true;
                return 0;
            case 4:
                bm0Var.f395709m = aVar3.k(iIntValue);
                bm0Var.f395710n = true;
                return 0;
            case 5:
                bm0Var.f395711o = aVar3.k(iIntValue);
                bm0Var.f395712p = true;
                return 0;
            case 6:
                bm0Var.f395713q = aVar3.i(iIntValue);
                bm0Var.f395714r = true;
                return 0;
            case 7:
                bm0Var.f395715s = aVar3.k(iIntValue);
                bm0Var.f395716t = true;
                return 0;
            case 8:
                bm0Var.f395717u = aVar3.k(iIntValue);
                bm0Var.f395718v = true;
                return 0;
            case 9:
                bm0Var.f395719w = aVar3.k(iIntValue);
                bm0Var.f395720x = true;
                return 0;
            case 10:
                bm0Var.f395721y = aVar3.k(iIntValue);
                bm0Var.f395722z = true;
                return 0;
            case 11:
                bm0Var.A = aVar3.k(iIntValue);
                return 0;
            case 12:
                bm0Var.B = aVar3.k(iIntValue);
                bm0Var.C = true;
                return 0;
            default:
                return -1;
        }
    }
}

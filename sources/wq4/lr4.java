package wq4;

/* loaded from: classes10.dex */
public class lr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404340d;

    /* renamed from: e, reason: collision with root package name */
    public String f404341e;

    /* renamed from: f, reason: collision with root package name */
    public double f404342f;

    /* renamed from: g, reason: collision with root package name */
    public double f404343g;

    /* renamed from: h, reason: collision with root package name */
    public String f404344h;

    /* renamed from: i, reason: collision with root package name */
    public String f404345i;

    /* renamed from: m, reason: collision with root package name */
    public String f404346m;

    /* renamed from: n, reason: collision with root package name */
    public String f404347n;

    /* renamed from: o, reason: collision with root package name */
    public String f404348o;

    /* renamed from: p, reason: collision with root package name */
    public String f404349p;

    /* renamed from: q, reason: collision with root package name */
    public String f404350q;

    /* renamed from: r, reason: collision with root package name */
    public String f404351r;

    /* renamed from: s, reason: collision with root package name */
    public float f404352s;

    /* renamed from: t, reason: collision with root package name */
    public String f404353t;

    /* renamed from: u, reason: collision with root package name */
    public String f404354u;

    /* renamed from: v, reason: collision with root package name */
    public String f404355v;

    /* renamed from: w, reason: collision with root package name */
    public int f404356w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lr4)) {
            return false;
        }
        lr4 lr4Var = (lr4) fVar;
        return oy0.f.a(this.f404340d, lr4Var.f404340d) && oy0.f.a(this.f404341e, lr4Var.f404341e) && oy0.f.a(Double.valueOf(this.f404342f), Double.valueOf(lr4Var.f404342f)) && oy0.f.a(Double.valueOf(this.f404343g), Double.valueOf(lr4Var.f404343g)) && oy0.f.a(this.f404344h, lr4Var.f404344h) && oy0.f.a(this.f404345i, lr4Var.f404345i) && oy0.f.a(this.f404346m, lr4Var.f404346m) && oy0.f.a(this.f404347n, lr4Var.f404347n) && oy0.f.a(this.f404348o, lr4Var.f404348o) && oy0.f.a(this.f404349p, lr4Var.f404349p) && oy0.f.a(this.f404350q, lr4Var.f404350q) && oy0.f.a(this.f404351r, lr4Var.f404351r) && oy0.f.a(Float.valueOf(this.f404352s), Float.valueOf(lr4Var.f404352s)) && oy0.f.a(this.f404353t, lr4Var.f404353t) && oy0.f.a(this.f404354u, lr4Var.f404354u) && oy0.f.a(this.f404355v, lr4Var.f404355v) && oy0.f.a(Integer.valueOf(this.f404356w), Integer.valueOf(lr4Var.f404356w));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404340d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404341e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.c(3, this.f404342f);
            aVar.c(4, this.f404343g);
            String str3 = this.f404344h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f404345i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f404346m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f404347n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f404348o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f404349p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            String str9 = this.f404350q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f404351r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            aVar.d(13, this.f404352s);
            String str11 = this.f404353t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f404354u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f404355v;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            aVar.e(17, this.f404356w);
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f404340d;
            int iJ = str14 != null ? gl5.a.j(1, str14) + 0 : 0;
            String str15 = this.f404341e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            int iC = iJ + gl5.a.c(3, this.f404342f) + gl5.a.c(4, this.f404343g);
            String str16 = this.f404344h;
            if (str16 != null) {
                iC += gl5.a.j(5, str16);
            }
            String str17 = this.f404345i;
            if (str17 != null) {
                iC += gl5.a.j(6, str17);
            }
            String str18 = this.f404346m;
            if (str18 != null) {
                iC += gl5.a.j(7, str18);
            }
            String str19 = this.f404347n;
            if (str19 != null) {
                iC += gl5.a.j(8, str19);
            }
            String str20 = this.f404348o;
            if (str20 != null) {
                iC += gl5.a.j(9, str20);
            }
            String str21 = this.f404349p;
            if (str21 != null) {
                iC += gl5.a.j(10, str21);
            }
            String str22 = this.f404350q;
            if (str22 != null) {
                iC += gl5.a.j(11, str22);
            }
            String str23 = this.f404351r;
            if (str23 != null) {
                iC += gl5.a.j(12, str23);
            }
            int iD = iC + gl5.a.d(13, this.f404352s);
            String str24 = this.f404353t;
            if (str24 != null) {
                iD += gl5.a.j(14, str24);
            }
            String str25 = this.f404354u;
            if (str25 != null) {
                iD += gl5.a.j(15, str25);
            }
            String str26 = this.f404355v;
            if (str26 != null) {
                iD += gl5.a.j(16, str26);
            }
            return iD + gl5.a.e(17, this.f404356w);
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
        lr4 lr4Var = (lr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lr4Var.f404340d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lr4Var.f404341e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lr4Var.f404342f = aVar3.e(iIntValue);
                return 0;
            case 4:
                lr4Var.f404343g = aVar3.e(iIntValue);
                return 0;
            case 5:
                lr4Var.f404344h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lr4Var.f404345i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lr4Var.f404346m = aVar3.k(iIntValue);
                return 0;
            case 8:
                lr4Var.f404347n = aVar3.k(iIntValue);
                return 0;
            case 9:
                lr4Var.f404348o = aVar3.k(iIntValue);
                return 0;
            case 10:
                lr4Var.f404349p = aVar3.k(iIntValue);
                return 0;
            case 11:
                lr4Var.f404350q = aVar3.k(iIntValue);
                return 0;
            case 12:
                lr4Var.f404351r = aVar3.k(iIntValue);
                return 0;
            case 13:
                lr4Var.f404352s = aVar3.f(iIntValue);
                return 0;
            case 14:
                lr4Var.f404353t = aVar3.k(iIntValue);
                return 0;
            case 15:
                lr4Var.f404354u = aVar3.k(iIntValue);
                return 0;
            case 16:
                lr4Var.f404355v = aVar3.k(iIntValue);
                return 0;
            case 17:
                lr4Var.f404356w = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

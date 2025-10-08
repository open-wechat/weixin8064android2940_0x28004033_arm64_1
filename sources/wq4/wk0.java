package wq4;

/* loaded from: classes7.dex */
public class wk0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413500d;

    /* renamed from: e, reason: collision with root package name */
    public String f413501e;

    /* renamed from: f, reason: collision with root package name */
    public int f413502f;

    /* renamed from: g, reason: collision with root package name */
    public String f413503g;

    /* renamed from: h, reason: collision with root package name */
    public int f413504h;

    /* renamed from: i, reason: collision with root package name */
    public String f413505i;

    /* renamed from: m, reason: collision with root package name */
    public String f413506m;

    /* renamed from: n, reason: collision with root package name */
    public int f413507n;

    /* renamed from: o, reason: collision with root package name */
    public int f413508o;

    /* renamed from: p, reason: collision with root package name */
    public int f413509p;

    /* renamed from: q, reason: collision with root package name */
    public String f413510q;

    /* renamed from: r, reason: collision with root package name */
    public int f413511r;

    /* renamed from: s, reason: collision with root package name */
    public int f413512s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wk0)) {
            return false;
        }
        wk0 wk0Var = (wk0) fVar;
        return oy0.f.a(this.f413500d, wk0Var.f413500d) && oy0.f.a(this.f413501e, wk0Var.f413501e) && oy0.f.a(Integer.valueOf(this.f413502f), Integer.valueOf(wk0Var.f413502f)) && oy0.f.a(this.f413503g, wk0Var.f413503g) && oy0.f.a(Integer.valueOf(this.f413504h), Integer.valueOf(wk0Var.f413504h)) && oy0.f.a(this.f413505i, wk0Var.f413505i) && oy0.f.a(this.f413506m, wk0Var.f413506m) && oy0.f.a(Integer.valueOf(this.f413507n), Integer.valueOf(wk0Var.f413507n)) && oy0.f.a(Integer.valueOf(this.f413508o), Integer.valueOf(wk0Var.f413508o)) && oy0.f.a(Integer.valueOf(this.f413509p), Integer.valueOf(wk0Var.f413509p)) && oy0.f.a(this.f413510q, wk0Var.f413510q) && oy0.f.a(Integer.valueOf(this.f413511r), Integer.valueOf(wk0Var.f413511r)) && oy0.f.a(Integer.valueOf(this.f413512s), Integer.valueOf(wk0Var.f413512s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413500d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413501e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f413502f);
            String str3 = this.f413503g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f413504h);
            String str4 = this.f413505i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f413506m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f413507n);
            aVar.e(9, this.f413508o);
            aVar.e(10, this.f413509p);
            String str6 = this.f413510q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.f413511r);
            aVar.e(13, this.f413512s);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f413500d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f413501e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f413502f);
            String str9 = this.f413503g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            int iE2 = iE + gl5.a.e(5, this.f413504h);
            String str10 = this.f413505i;
            if (str10 != null) {
                iE2 += gl5.a.j(6, str10);
            }
            String str11 = this.f413506m;
            if (str11 != null) {
                iE2 += gl5.a.j(7, str11);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f413507n) + gl5.a.e(9, this.f413508o) + gl5.a.e(10, this.f413509p);
            String str12 = this.f413510q;
            if (str12 != null) {
                iE3 += gl5.a.j(11, str12);
            }
            return iE3 + gl5.a.e(12, this.f413511r) + gl5.a.e(13, this.f413512s);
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
        wk0 wk0Var = (wk0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wk0Var.f413500d = aVar3.k(iIntValue);
                return 0;
            case 2:
                wk0Var.f413501e = aVar3.k(iIntValue);
                return 0;
            case 3:
                wk0Var.f413502f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wk0Var.f413503g = aVar3.k(iIntValue);
                return 0;
            case 5:
                wk0Var.f413504h = aVar3.g(iIntValue);
                return 0;
            case 6:
                wk0Var.f413505i = aVar3.k(iIntValue);
                return 0;
            case 7:
                wk0Var.f413506m = aVar3.k(iIntValue);
                return 0;
            case 8:
                wk0Var.f413507n = aVar3.g(iIntValue);
                return 0;
            case 9:
                wk0Var.f413508o = aVar3.g(iIntValue);
                return 0;
            case 10:
                wk0Var.f413509p = aVar3.g(iIntValue);
                return 0;
            case 11:
                wk0Var.f413510q = aVar3.k(iIntValue);
                return 0;
            case 12:
                wk0Var.f413511r = aVar3.g(iIntValue);
                return 0;
            case 13:
                wk0Var.f413512s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package rn0;

/* loaded from: classes9.dex */
public class o0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f347377d;

    /* renamed from: e, reason: collision with root package name */
    public String f347378e;

    /* renamed from: f, reason: collision with root package name */
    public String f347379f;

    /* renamed from: g, reason: collision with root package name */
    public String f347380g;

    /* renamed from: h, reason: collision with root package name */
    public String f347381h;

    /* renamed from: i, reason: collision with root package name */
    public String f347382i;

    /* renamed from: m, reason: collision with root package name */
    public String f347383m;

    /* renamed from: n, reason: collision with root package name */
    public int f347384n;

    /* renamed from: o, reason: collision with root package name */
    public String f347385o;

    /* renamed from: p, reason: collision with root package name */
    public int f347386p;

    /* renamed from: q, reason: collision with root package name */
    public String f347387q;

    /* renamed from: r, reason: collision with root package name */
    public String f347388r;

    /* renamed from: s, reason: collision with root package name */
    public String f347389s;

    /* renamed from: t, reason: collision with root package name */
    public int f347390t;

    /* renamed from: u, reason: collision with root package name */
    public int f347391u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) fVar;
        return oy0.f.a(this.f347377d, o0Var.f347377d) && oy0.f.a(this.f347378e, o0Var.f347378e) && oy0.f.a(this.f347379f, o0Var.f347379f) && oy0.f.a(this.f347380g, o0Var.f347380g) && oy0.f.a(this.f347381h, o0Var.f347381h) && oy0.f.a(this.f347382i, o0Var.f347382i) && oy0.f.a(this.f347383m, o0Var.f347383m) && oy0.f.a(Integer.valueOf(this.f347384n), Integer.valueOf(o0Var.f347384n)) && oy0.f.a(this.f347385o, o0Var.f347385o) && oy0.f.a(Integer.valueOf(this.f347386p), Integer.valueOf(o0Var.f347386p)) && oy0.f.a(this.f347387q, o0Var.f347387q) && oy0.f.a(this.f347388r, o0Var.f347388r) && oy0.f.a(this.f347389s, o0Var.f347389s) && oy0.f.a(Integer.valueOf(this.f347390t), Integer.valueOf(o0Var.f347390t)) && oy0.f.a(Integer.valueOf(this.f347391u), Integer.valueOf(o0Var.f347391u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f347377d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f347378e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f347379f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f347380g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f347381h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f347382i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f347383m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f347384n);
            String str8 = this.f347385o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f347386p);
            String str9 = this.f347387q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f347388r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.f347389s;
            if (str11 != null) {
                aVar.j(13, str11);
            }
            aVar.e(14, this.f347390t);
            aVar.e(15, this.f347391u);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f347377d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f347378e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f347379f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f347380g;
            if (str15 != null) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f347381h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            String str17 = this.f347382i;
            if (str17 != null) {
                iJ += gl5.a.j(6, str17);
            }
            String str18 = this.f347383m;
            if (str18 != null) {
                iJ += gl5.a.j(7, str18);
            }
            int iE = iJ + gl5.a.e(8, this.f347384n);
            String str19 = this.f347385o;
            if (str19 != null) {
                iE += gl5.a.j(9, str19);
            }
            int iE2 = iE + gl5.a.e(10, this.f347386p);
            String str20 = this.f347387q;
            if (str20 != null) {
                iE2 += gl5.a.j(11, str20);
            }
            String str21 = this.f347388r;
            if (str21 != null) {
                iE2 += gl5.a.j(12, str21);
            }
            String str22 = this.f347389s;
            if (str22 != null) {
                iE2 += gl5.a.j(13, str22);
            }
            return iE2 + gl5.a.e(14, this.f347390t) + gl5.a.e(15, this.f347391u);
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
        o0 o0Var = (o0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                o0Var.f347377d = aVar3.k(iIntValue);
                return 0;
            case 2:
                o0Var.f347378e = aVar3.k(iIntValue);
                return 0;
            case 3:
                o0Var.f347379f = aVar3.k(iIntValue);
                return 0;
            case 4:
                o0Var.f347380g = aVar3.k(iIntValue);
                return 0;
            case 5:
                o0Var.f347381h = aVar3.k(iIntValue);
                return 0;
            case 6:
                o0Var.f347382i = aVar3.k(iIntValue);
                return 0;
            case 7:
                o0Var.f347383m = aVar3.k(iIntValue);
                return 0;
            case 8:
                o0Var.f347384n = aVar3.g(iIntValue);
                return 0;
            case 9:
                o0Var.f347385o = aVar3.k(iIntValue);
                return 0;
            case 10:
                o0Var.f347386p = aVar3.g(iIntValue);
                return 0;
            case 11:
                o0Var.f347387q = aVar3.k(iIntValue);
                return 0;
            case 12:
                o0Var.f347388r = aVar3.k(iIntValue);
                return 0;
            case 13:
                o0Var.f347389s = aVar3.k(iIntValue);
                return 0;
            case 14:
                o0Var.f347390t = aVar3.g(iIntValue);
                return 0;
            case 15:
                o0Var.f347391u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

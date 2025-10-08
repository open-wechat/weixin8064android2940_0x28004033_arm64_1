package gf5;

/* loaded from: classes2.dex */
public class n20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242603d;

    /* renamed from: e, reason: collision with root package name */
    public String f242604e;

    /* renamed from: f, reason: collision with root package name */
    public String f242605f;

    /* renamed from: g, reason: collision with root package name */
    public String f242606g;

    /* renamed from: h, reason: collision with root package name */
    public String f242607h;

    /* renamed from: i, reason: collision with root package name */
    public String f242608i;

    /* renamed from: m, reason: collision with root package name */
    public String f242609m;

    /* renamed from: n, reason: collision with root package name */
    public long f242610n;

    /* renamed from: o, reason: collision with root package name */
    public String f242611o;

    /* renamed from: p, reason: collision with root package name */
    public String f242612p;

    /* renamed from: q, reason: collision with root package name */
    public String f242613q;

    /* renamed from: r, reason: collision with root package name */
    public String f242614r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f242615s = new boolean[13];

    static {
        new n20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n20 parseFrom(byte[] bArr) {
        return (n20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n20)) {
            return false;
        }
        n20 n20Var = (n20) fVar;
        return oy0.f.a(Integer.valueOf(this.f242603d), Integer.valueOf(n20Var.f242603d)) && oy0.f.a(this.f242604e, n20Var.f242604e) && oy0.f.a(this.f242605f, n20Var.f242605f) && oy0.f.a(this.f242606g, n20Var.f242606g) && oy0.f.a(this.f242607h, n20Var.f242607h) && oy0.f.a(this.f242608i, n20Var.f242608i) && oy0.f.a(this.f242609m, n20Var.f242609m) && oy0.f.a(Long.valueOf(this.f242610n), Long.valueOf(n20Var.f242610n)) && oy0.f.a(this.f242611o, n20Var.f242611o) && oy0.f.a(this.f242612p, n20Var.f242612p) && oy0.f.a(this.f242613q, n20Var.f242613q) && oy0.f.a(this.f242614r, n20Var.f242614r);
    }

    public String getFinderUsername() {
        return this.f242615s[3] ? this.f242605f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242615s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242603d);
            }
            String str = this.f242604e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f242605f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f242606g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f242607h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f242608i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            String str6 = this.f242609m;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            if (zArr[8]) {
                aVar.h(8, this.f242610n);
            }
            String str7 = this.f242611o;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            String str8 = this.f242612p;
            if (str8 != null && zArr[10]) {
                aVar.j(10, str8);
            }
            String str9 = this.f242613q;
            if (str9 != null && zArr[11]) {
                aVar.j(11, str9);
            }
            String str10 = this.f242614r;
            if (str10 == null || !zArr[12]) {
                return 0;
            }
            aVar.j(12, str10);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242603d) : 0;
            String str11 = this.f242604e;
            if (str11 != null && zArr[2]) {
                iE += gl5.a.j(2, str11);
            }
            String str12 = this.f242605f;
            if (str12 != null && zArr[3]) {
                iE += gl5.a.j(3, str12);
            }
            String str13 = this.f242606g;
            if (str13 != null && zArr[4]) {
                iE += gl5.a.j(4, str13);
            }
            String str14 = this.f242607h;
            if (str14 != null && zArr[5]) {
                iE += gl5.a.j(5, str14);
            }
            String str15 = this.f242608i;
            if (str15 != null && zArr[6]) {
                iE += gl5.a.j(6, str15);
            }
            String str16 = this.f242609m;
            if (str16 != null && zArr[7]) {
                iE += gl5.a.j(7, str16);
            }
            if (zArr[8]) {
                iE += gl5.a.h(8, this.f242610n);
            }
            String str17 = this.f242611o;
            if (str17 != null && zArr[9]) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f242612p;
            if (str18 != null && zArr[10]) {
                iE += gl5.a.j(10, str18);
            }
            String str19 = this.f242613q;
            if (str19 != null && zArr[11]) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.f242614r;
            return (str20 == null || !zArr[12]) ? iE : iE + gl5.a.j(12, str20);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f242603d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242604e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242605f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242606g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242607h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242608i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242609m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f242610n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242611o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242612p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242613q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242614r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}

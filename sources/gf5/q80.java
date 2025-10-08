package gf5;

/* loaded from: classes10.dex */
public class q80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243616d;

    /* renamed from: e, reason: collision with root package name */
    public String f243617e;

    /* renamed from: f, reason: collision with root package name */
    public String f243618f;

    /* renamed from: g, reason: collision with root package name */
    public String f243619g;

    /* renamed from: h, reason: collision with root package name */
    public String f243620h;

    /* renamed from: i, reason: collision with root package name */
    public String f243621i;

    /* renamed from: m, reason: collision with root package name */
    public String f243622m;

    /* renamed from: n, reason: collision with root package name */
    public String f243623n;

    /* renamed from: o, reason: collision with root package name */
    public String f243624o;

    /* renamed from: p, reason: collision with root package name */
    public String f243625p;

    /* renamed from: q, reason: collision with root package name */
    public String f243626q;

    /* renamed from: r, reason: collision with root package name */
    public String f243627r;

    /* renamed from: s, reason: collision with root package name */
    public String f243628s;

    /* renamed from: t, reason: collision with root package name */
    public String f243629t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f243630u = new boolean[15];

    static {
        new q80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q80 parseFrom(byte[] bArr) {
        return (q80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q80)) {
            return false;
        }
        q80 q80Var = (q80) fVar;
        return oy0.f.a(this.f243616d, q80Var.f243616d) && oy0.f.a(this.f243617e, q80Var.f243617e) && oy0.f.a(this.f243618f, q80Var.f243618f) && oy0.f.a(this.f243619g, q80Var.f243619g) && oy0.f.a(this.f243620h, q80Var.f243620h) && oy0.f.a(this.f243621i, q80Var.f243621i) && oy0.f.a(this.f243622m, q80Var.f243622m) && oy0.f.a(this.f243623n, q80Var.f243623n) && oy0.f.a(this.f243624o, q80Var.f243624o) && oy0.f.a(this.f243625p, q80Var.f243625p) && oy0.f.a(this.f243626q, q80Var.f243626q) && oy0.f.a(this.f243627r, q80Var.f243627r) && oy0.f.a(this.f243628s, q80Var.f243628s) && oy0.f.a(this.f243629t, q80Var.f243629t);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243630u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243616d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243617e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f243618f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f243619g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f243620h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f243621i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f243622m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            String str8 = this.f243623n;
            if (str8 != null && zArr[8]) {
                aVar.j(8, str8);
            }
            String str9 = this.f243624o;
            if (str9 != null && zArr[9]) {
                aVar.j(9, str9);
            }
            String str10 = this.f243625p;
            if (str10 != null && zArr[10]) {
                aVar.j(10, str10);
            }
            String str11 = this.f243626q;
            if (str11 != null && zArr[11]) {
                aVar.j(11, str11);
            }
            String str12 = this.f243627r;
            if (str12 != null && zArr[12]) {
                aVar.j(12, str12);
            }
            String str13 = this.f243628s;
            if (str13 != null && zArr[13]) {
                aVar.j(13, str13);
            }
            String str14 = this.f243629t;
            if (str14 == null || !zArr[14]) {
                return 0;
            }
            aVar.j(14, str14);
            return 0;
        }
        if (i16 == 1) {
            String str15 = this.f243616d;
            int iJ = (str15 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str15);
            String str16 = this.f243617e;
            if (str16 != null && zArr[2]) {
                iJ += gl5.a.j(2, str16);
            }
            String str17 = this.f243618f;
            if (str17 != null && zArr[3]) {
                iJ += gl5.a.j(3, str17);
            }
            String str18 = this.f243619g;
            if (str18 != null && zArr[4]) {
                iJ += gl5.a.j(4, str18);
            }
            String str19 = this.f243620h;
            if (str19 != null && zArr[5]) {
                iJ += gl5.a.j(5, str19);
            }
            String str20 = this.f243621i;
            if (str20 != null && zArr[6]) {
                iJ += gl5.a.j(6, str20);
            }
            String str21 = this.f243622m;
            if (str21 != null && zArr[7]) {
                iJ += gl5.a.j(7, str21);
            }
            String str22 = this.f243623n;
            if (str22 != null && zArr[8]) {
                iJ += gl5.a.j(8, str22);
            }
            String str23 = this.f243624o;
            if (str23 != null && zArr[9]) {
                iJ += gl5.a.j(9, str23);
            }
            String str24 = this.f243625p;
            if (str24 != null && zArr[10]) {
                iJ += gl5.a.j(10, str24);
            }
            String str25 = this.f243626q;
            if (str25 != null && zArr[11]) {
                iJ += gl5.a.j(11, str25);
            }
            String str26 = this.f243627r;
            if (str26 != null && zArr[12]) {
                iJ += gl5.a.j(12, str26);
            }
            String str27 = this.f243628s;
            if (str27 != null && zArr[13]) {
                iJ += gl5.a.j(13, str27);
            }
            String str28 = this.f243629t;
            return (str28 == null || !zArr[14]) ? iJ : iJ + gl5.a.j(14, str28);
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
                this.f243616d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243617e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243618f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243619g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243620h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243621i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243622m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243623n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243624o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243625p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243626q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243627r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243628s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f243629t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }
}

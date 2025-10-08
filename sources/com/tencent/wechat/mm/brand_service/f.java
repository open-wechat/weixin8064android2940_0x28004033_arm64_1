package com.tencent.wechat.mm.brand_service;

/* loaded from: classes12.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203759d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203760e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203761f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203762g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203763h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f203764i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f203765m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f203766n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203767o = "";

    /* renamed from: p, reason: collision with root package name */
    public int f203768p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f203769q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f203770r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f203771s = "";

    /* renamed from: t, reason: collision with root package name */
    public int f203772t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f203773u = 0;

    static {
        new f();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f parseFrom(byte[] bArr) {
        return (f) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f203759d, fVar2.f203759d) && oy0.f.a(this.f203760e, fVar2.f203760e) && oy0.f.a(this.f203761f, fVar2.f203761f) && oy0.f.a(this.f203762g, fVar2.f203762g) && oy0.f.a(this.f203763h, fVar2.f203763h) && oy0.f.a(this.f203764i, fVar2.f203764i) && oy0.f.a(this.f203765m, fVar2.f203765m) && oy0.f.a(Integer.valueOf(this.f203766n), Integer.valueOf(fVar2.f203766n)) && oy0.f.a(this.f203767o, fVar2.f203767o) && oy0.f.a(Integer.valueOf(this.f203768p), Integer.valueOf(fVar2.f203768p)) && oy0.f.a(this.f203769q, fVar2.f203769q) && oy0.f.a(this.f203770r, fVar2.f203770r) && oy0.f.a(this.f203771s, fVar2.f203771s) && oy0.f.a(Integer.valueOf(this.f203772t), Integer.valueOf(fVar2.f203772t)) && oy0.f.a(Integer.valueOf(this.f203773u), Integer.valueOf(fVar2.f203773u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203759d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203760e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203761f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203762g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f203763h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f203764i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f203765m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f203766n);
            String str8 = this.f203767o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f203768p);
            String str9 = this.f203769q;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            String str10 = this.f203770r;
            if (str10 != null) {
                aVar.j(12, str10);
            }
            String str11 = this.f203771s;
            if (str11 != null) {
                aVar.j(13, str11);
            }
            aVar.e(14, this.f203772t);
            aVar.e(15, this.f203773u);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f203759d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f203760e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f203761f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f203762g;
            if (str15 != null) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f203763h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            String str17 = this.f203764i;
            if (str17 != null) {
                iJ += gl5.a.j(6, str17);
            }
            String str18 = this.f203765m;
            if (str18 != null) {
                iJ += gl5.a.j(7, str18);
            }
            int iE = iJ + gl5.a.e(8, this.f203766n);
            String str19 = this.f203767o;
            if (str19 != null) {
                iE += gl5.a.j(9, str19);
            }
            int iE2 = iE + gl5.a.e(10, this.f203768p);
            String str20 = this.f203769q;
            if (str20 != null) {
                iE2 += gl5.a.j(11, str20);
            }
            String str21 = this.f203770r;
            if (str21 != null) {
                iE2 += gl5.a.j(12, str21);
            }
            String str22 = this.f203771s;
            if (str22 != null) {
                iE2 += gl5.a.j(13, str22);
            }
            return iE2 + gl5.a.e(14, this.f203772t) + gl5.a.e(15, this.f203773u);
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
                this.f203759d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203760e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203761f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203762g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203763h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203764i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203765m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203766n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203767o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203768p = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f203769q = aVar3.k(iIntValue);
                return 0;
            case 12:
                this.f203770r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f203771s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203772t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203773u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

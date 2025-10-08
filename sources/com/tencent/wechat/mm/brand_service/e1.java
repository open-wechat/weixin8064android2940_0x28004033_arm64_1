package com.tencent.wechat.mm.brand_service;

/* loaded from: classes2.dex */
public class e1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203744d;

    /* renamed from: e, reason: collision with root package name */
    public String f203745e;

    /* renamed from: f, reason: collision with root package name */
    public String f203746f;

    /* renamed from: g, reason: collision with root package name */
    public String f203747g;

    /* renamed from: h, reason: collision with root package name */
    public String f203748h;

    /* renamed from: i, reason: collision with root package name */
    public int f203749i;

    /* renamed from: m, reason: collision with root package name */
    public int f203750m;

    /* renamed from: n, reason: collision with root package name */
    public int f203751n;

    /* renamed from: o, reason: collision with root package name */
    public String f203752o;

    /* renamed from: p, reason: collision with root package name */
    public String f203753p;

    /* renamed from: q, reason: collision with root package name */
    public int f203754q;

    /* renamed from: r, reason: collision with root package name */
    public String f203755r;

    /* renamed from: s, reason: collision with root package name */
    public String f203756s;

    /* renamed from: t, reason: collision with root package name */
    public long f203757t;

    /* renamed from: u, reason: collision with root package name */
    public int f203758u;

    static {
        new e1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e1 parseFrom(byte[] bArr) {
        return (e1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) fVar;
        return oy0.f.a(this.f203744d, e1Var.f203744d) && oy0.f.a(this.f203745e, e1Var.f203745e) && oy0.f.a(this.f203746f, e1Var.f203746f) && oy0.f.a(this.f203747g, e1Var.f203747g) && oy0.f.a(this.f203748h, e1Var.f203748h) && oy0.f.a(Integer.valueOf(this.f203749i), Integer.valueOf(e1Var.f203749i)) && oy0.f.a(Integer.valueOf(this.f203750m), Integer.valueOf(e1Var.f203750m)) && oy0.f.a(Integer.valueOf(this.f203751n), Integer.valueOf(e1Var.f203751n)) && oy0.f.a(this.f203752o, e1Var.f203752o) && oy0.f.a(this.f203753p, e1Var.f203753p) && oy0.f.a(Integer.valueOf(this.f203754q), Integer.valueOf(e1Var.f203754q)) && oy0.f.a(this.f203755r, e1Var.f203755r) && oy0.f.a(this.f203756s, e1Var.f203756s) && oy0.f.a(Long.valueOf(this.f203757t), Long.valueOf(e1Var.f203757t)) && oy0.f.a(Integer.valueOf(this.f203758u), Integer.valueOf(e1Var.f203758u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203744d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203745e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203746f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203747g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f203748h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f203749i);
            aVar.e(7, this.f203750m);
            aVar.e(8, this.f203751n);
            String str6 = this.f203752o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f203753p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f203754q);
            String str8 = this.f203755r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f203756s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            aVar.h(14, this.f203757t);
            aVar.e(15, this.f203758u);
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f203744d;
            int iJ = str10 != null ? gl5.a.j(1, str10) + 0 : 0;
            String str11 = this.f203745e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f203746f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f203747g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f203748h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            int iE = iJ + gl5.a.e(6, this.f203749i) + gl5.a.e(7, this.f203750m) + gl5.a.e(8, this.f203751n);
            String str15 = this.f203752o;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            String str16 = this.f203753p;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            int iE2 = iE + gl5.a.e(11, this.f203754q);
            String str17 = this.f203755r;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            String str18 = this.f203756s;
            if (str18 != null) {
                iE2 += gl5.a.j(13, str18);
            }
            return iE2 + gl5.a.h(14, this.f203757t) + gl5.a.e(15, this.f203758u);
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
                this.f203744d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203745e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203746f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203747g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203748h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203749i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203750m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203751n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203752o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203753p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203754q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f203755r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f203756s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203757t = aVar3.i(iIntValue);
                return 0;
            case 15:
                this.f203758u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public class q3 extends com.tencent.mm.protobuf.f {

    /* renamed from: v, reason: collision with root package name */
    public static final q3 f203445v = new q3();

    /* renamed from: d, reason: collision with root package name */
    public String f203446d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f203447e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203448f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203449g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203450h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f203451i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f203452m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f203453n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203454o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f203455p = "";

    /* renamed from: q, reason: collision with root package name */
    public int f203456q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f203457r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f203458s = "";

    /* renamed from: t, reason: collision with root package name */
    public long f203459t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f203460u = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q3 parseFrom(byte[] bArr) {
        return (q3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q3)) {
            return false;
        }
        q3 q3Var = (q3) fVar;
        return oy0.f.a(this.f203446d, q3Var.f203446d) && oy0.f.a(this.f203447e, q3Var.f203447e) && oy0.f.a(this.f203448f, q3Var.f203448f) && oy0.f.a(this.f203449g, q3Var.f203449g) && oy0.f.a(this.f203450h, q3Var.f203450h) && oy0.f.a(Integer.valueOf(this.f203451i), Integer.valueOf(q3Var.f203451i)) && oy0.f.a(Integer.valueOf(this.f203452m), Integer.valueOf(q3Var.f203452m)) && oy0.f.a(Integer.valueOf(this.f203453n), Integer.valueOf(q3Var.f203453n)) && oy0.f.a(this.f203454o, q3Var.f203454o) && oy0.f.a(this.f203455p, q3Var.f203455p) && oy0.f.a(Integer.valueOf(this.f203456q), Integer.valueOf(q3Var.f203456q)) && oy0.f.a(this.f203457r, q3Var.f203457r) && oy0.f.a(this.f203458s, q3Var.f203458s) && oy0.f.a(Long.valueOf(this.f203459t), Long.valueOf(q3Var.f203459t)) && oy0.f.a(Integer.valueOf(this.f203460u), Integer.valueOf(q3Var.f203460u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203446d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203447e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203448f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203449g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f203450h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f203451i);
            aVar.e(7, this.f203452m);
            aVar.e(8, this.f203453n);
            String str6 = this.f203454o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f203455p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.e(11, this.f203456q);
            String str8 = this.f203457r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            String str9 = this.f203458s;
            if (str9 != null) {
                aVar.j(13, str9);
            }
            aVar.h(14, this.f203459t);
            aVar.e(15, this.f203460u);
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f203446d;
            int iJ = str10 != null ? gl5.a.j(1, str10) + 0 : 0;
            String str11 = this.f203447e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f203448f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f203449g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f203450h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            int iE = iJ + gl5.a.e(6, this.f203451i) + gl5.a.e(7, this.f203452m) + gl5.a.e(8, this.f203453n);
            String str15 = this.f203454o;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            String str16 = this.f203455p;
            if (str16 != null) {
                iE += gl5.a.j(10, str16);
            }
            int iE2 = iE + gl5.a.e(11, this.f203456q);
            String str17 = this.f203457r;
            if (str17 != null) {
                iE2 += gl5.a.j(12, str17);
            }
            String str18 = this.f203458s;
            if (str18 != null) {
                iE2 += gl5.a.j(13, str18);
            }
            return iE2 + gl5.a.h(14, this.f203459t) + gl5.a.e(15, this.f203460u);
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
                this.f203446d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203447e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203448f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203449g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203450h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f203451i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203452m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203453n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203454o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f203455p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f203456q = aVar3.g(iIntValue);
                return 0;
            case 12:
                this.f203457r = aVar3.k(iIntValue);
                return 0;
            case 13:
                this.f203458s = aVar3.k(iIntValue);
                return 0;
            case 14:
                this.f203459t = aVar3.i(iIntValue);
                return 0;
            case 15:
                this.f203460u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes10.dex */
public class u4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f136925d;

    /* renamed from: e */
    public String f136926e;

    /* renamed from: f */
    public long f136927f;

    /* renamed from: g */
    public String f136928g;

    /* renamed from: h */
    public String f136929h;

    /* renamed from: i */
    public String f136930i;

    /* renamed from: m */
    public String f136931m;

    /* renamed from: n */
    public String f136932n;

    /* renamed from: o */
    public String f136933o;

    /* renamed from: p */
    public String f136934p;

    /* renamed from: q */
    public boolean f136935q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) fVar;
        return oy0.f.a(this.f136925d, u4Var.f136925d) && oy0.f.a(this.f136926e, u4Var.f136926e) && oy0.f.a(Long.valueOf(this.f136927f), Long.valueOf(u4Var.f136927f)) && oy0.f.a(this.f136928g, u4Var.f136928g) && oy0.f.a(this.f136929h, u4Var.f136929h) && oy0.f.a(this.f136930i, u4Var.f136930i) && oy0.f.a(this.f136931m, u4Var.f136931m) && oy0.f.a(this.f136932n, u4Var.f136932n) && oy0.f.a(this.f136933o, u4Var.f136933o) && oy0.f.a(this.f136934p, u4Var.f136934p) && oy0.f.a(Boolean.valueOf(this.f136935q), Boolean.valueOf(u4Var.f136935q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136925d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f136926e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f136927f);
            String str3 = this.f136928g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f136929h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f136930i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f136931m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f136932n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f136933o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f136934p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            aVar.a(11, this.f136935q);
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f136925d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f136926e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            int iH = iJ + gl5.a.h(3, this.f136927f);
            String str12 = this.f136928g;
            if (str12 != null) {
                iH += gl5.a.j(4, str12);
            }
            String str13 = this.f136929h;
            if (str13 != null) {
                iH += gl5.a.j(5, str13);
            }
            String str14 = this.f136930i;
            if (str14 != null) {
                iH += gl5.a.j(6, str14);
            }
            String str15 = this.f136931m;
            if (str15 != null) {
                iH += gl5.a.j(7, str15);
            }
            String str16 = this.f136932n;
            if (str16 != null) {
                iH += gl5.a.j(8, str16);
            }
            String str17 = this.f136933o;
            if (str17 != null) {
                iH += gl5.a.j(9, str17);
            }
            String str18 = this.f136934p;
            if (str18 != null) {
                iH += gl5.a.j(10, str18);
            }
            return iH + gl5.a.a(11, this.f136935q);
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
        u4 u4Var = (u4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u4Var.f136925d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u4Var.f136926e = aVar3.k(iIntValue);
                return 0;
            case 3:
                u4Var.f136927f = aVar3.i(iIntValue);
                return 0;
            case 4:
                u4Var.f136928g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u4Var.f136929h = aVar3.k(iIntValue);
                return 0;
            case 6:
                u4Var.f136930i = aVar3.k(iIntValue);
                return 0;
            case 7:
                u4Var.f136931m = aVar3.k(iIntValue);
                return 0;
            case 8:
                u4Var.f136932n = aVar3.k(iIntValue);
                return 0;
            case 9:
                u4Var.f136933o = aVar3.k(iIntValue);
                return 0;
            case 10:
                u4Var.f136934p = aVar3.k(iIntValue);
                return 0;
            case 11:
                u4Var.f136935q = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

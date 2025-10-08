package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes10.dex */
public class k0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f136728d;

    /* renamed from: e, reason: collision with root package name */
    public String f136729e;

    /* renamed from: f, reason: collision with root package name */
    public String f136730f;

    /* renamed from: g, reason: collision with root package name */
    public String f136731g;

    /* renamed from: h, reason: collision with root package name */
    public String f136732h;

    /* renamed from: i, reason: collision with root package name */
    public String f136733i;

    /* renamed from: m, reason: collision with root package name */
    public String f136734m;

    /* renamed from: n, reason: collision with root package name */
    public String f136735n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) fVar;
        return oy0.f.a(this.f136728d, k0Var.f136728d) && oy0.f.a(this.f136729e, k0Var.f136729e) && oy0.f.a(this.f136730f, k0Var.f136730f) && oy0.f.a(this.f136731g, k0Var.f136731g) && oy0.f.a(this.f136732h, k0Var.f136732h) && oy0.f.a(this.f136733i, k0Var.f136733i) && oy0.f.a(this.f136734m, k0Var.f136734m) && oy0.f.a(this.f136735n, k0Var.f136735n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f136728d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f136729e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f136730f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f136731g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f136732h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f136733i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f136734m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f136735n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f136728d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f136729e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f136730f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f136731g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f136732h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            String str14 = this.f136733i;
            if (str14 != null) {
                iJ += gl5.a.j(6, str14);
            }
            String str15 = this.f136734m;
            if (str15 != null) {
                iJ += gl5.a.j(7, str15);
            }
            String str16 = this.f136735n;
            return str16 != null ? iJ + gl5.a.j(8, str16) : iJ;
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
        k0 k0Var = (k0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                k0Var.f136728d = aVar3.k(iIntValue);
                return 0;
            case 2:
                k0Var.f136729e = aVar3.k(iIntValue);
                return 0;
            case 3:
                k0Var.f136730f = aVar3.k(iIntValue);
                return 0;
            case 4:
                k0Var.f136731g = aVar3.k(iIntValue);
                return 0;
            case 5:
                k0Var.f136732h = aVar3.k(iIntValue);
                return 0;
            case 6:
                k0Var.f136733i = aVar3.k(iIntValue);
                return 0;
            case 7:
                k0Var.f136734m = aVar3.k(iIntValue);
                return 0;
            case 8:
                k0Var.f136735n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

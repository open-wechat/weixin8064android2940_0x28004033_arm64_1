package wq4;

/* loaded from: classes13.dex */
public class u4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411291d;

    /* renamed from: e, reason: collision with root package name */
    public String f411292e;

    /* renamed from: f, reason: collision with root package name */
    public String f411293f;

    /* renamed from: g, reason: collision with root package name */
    public String f411294g;

    /* renamed from: h, reason: collision with root package name */
    public String f411295h;

    /* renamed from: i, reason: collision with root package name */
    public String f411296i;

    /* renamed from: m, reason: collision with root package name */
    public String f411297m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) fVar;
        return oy0.f.a(this.f411291d, u4Var.f411291d) && oy0.f.a(this.f411292e, u4Var.f411292e) && oy0.f.a(this.f411293f, u4Var.f411293f) && oy0.f.a(this.f411294g, u4Var.f411294g) && oy0.f.a(this.f411295h, u4Var.f411295h) && oy0.f.a(this.f411296i, u4Var.f411296i) && oy0.f.a(this.f411297m, u4Var.f411297m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411291d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411292e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411293f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f411294g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f411295h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f411296i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f411297m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f411291d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f411292e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f411293f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f411294g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f411295h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f411296i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f411297m;
            return str14 != null ? iJ + gl5.a.j(7, str14) : iJ;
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
                u4Var.f411291d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u4Var.f411292e = aVar3.k(iIntValue);
                return 0;
            case 3:
                u4Var.f411293f = aVar3.k(iIntValue);
                return 0;
            case 4:
                u4Var.f411294g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u4Var.f411295h = aVar3.k(iIntValue);
                return 0;
            case 6:
                u4Var.f411296i = aVar3.k(iIntValue);
                return 0;
            case 7:
                u4Var.f411297m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

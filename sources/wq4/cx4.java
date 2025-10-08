package wq4;

/* loaded from: classes2.dex */
public class cx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396857d;

    /* renamed from: e, reason: collision with root package name */
    public String f396858e;

    /* renamed from: f, reason: collision with root package name */
    public String f396859f;

    /* renamed from: g, reason: collision with root package name */
    public String f396860g;

    /* renamed from: h, reason: collision with root package name */
    public String f396861h;

    /* renamed from: i, reason: collision with root package name */
    public String f396862i;

    /* renamed from: m, reason: collision with root package name */
    public String f396863m;

    /* renamed from: n, reason: collision with root package name */
    public String f396864n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cx4)) {
            return false;
        }
        cx4 cx4Var = (cx4) fVar;
        return oy0.f.a(this.f396857d, cx4Var.f396857d) && oy0.f.a(this.f396858e, cx4Var.f396858e) && oy0.f.a(this.f396859f, cx4Var.f396859f) && oy0.f.a(this.f396860g, cx4Var.f396860g) && oy0.f.a(this.f396861h, cx4Var.f396861h) && oy0.f.a(this.f396862i, cx4Var.f396862i) && oy0.f.a(this.f396863m, cx4Var.f396863m) && oy0.f.a(this.f396864n, cx4Var.f396864n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396857d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396858e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396859f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396860g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f396861h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f396862i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f396863m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f396864n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f396857d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f396858e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f396859f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f396860g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f396861h;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f396862i;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            String str15 = this.f396863m;
            if (str15 != null) {
                iJ += gl5.a.j(8, str15);
            }
            String str16 = this.f396864n;
            return str16 != null ? iJ + gl5.a.j(9, str16) : iJ;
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
        cx4 cx4Var = (cx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cx4Var.f396857d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cx4Var.f396858e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cx4Var.f396859f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cx4Var.f396860g = aVar3.k(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                cx4Var.f396861h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cx4Var.f396862i = aVar3.k(iIntValue);
                return 0;
            case 8:
                cx4Var.f396863m = aVar3.k(iIntValue);
                return 0;
            case 9:
                cx4Var.f396864n = aVar3.k(iIntValue);
                return 0;
        }
    }
}

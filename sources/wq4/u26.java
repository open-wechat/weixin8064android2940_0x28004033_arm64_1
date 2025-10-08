package wq4;

/* loaded from: classes3.dex */
public class u26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411249d;

    /* renamed from: e, reason: collision with root package name */
    public int f411250e;

    /* renamed from: f, reason: collision with root package name */
    public String f411251f;

    /* renamed from: g, reason: collision with root package name */
    public String f411252g;

    /* renamed from: h, reason: collision with root package name */
    public String f411253h;

    /* renamed from: i, reason: collision with root package name */
    public String f411254i;

    /* renamed from: m, reason: collision with root package name */
    public String f411255m;

    /* renamed from: n, reason: collision with root package name */
    public String f411256n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u26)) {
            return false;
        }
        u26 u26Var = (u26) fVar;
        return oy0.f.a(this.f411249d, u26Var.f411249d) && oy0.f.a(Integer.valueOf(this.f411250e), Integer.valueOf(u26Var.f411250e)) && oy0.f.a(this.f411251f, u26Var.f411251f) && oy0.f.a(this.f411252g, u26Var.f411252g) && oy0.f.a(this.f411253h, u26Var.f411253h) && oy0.f.a(this.f411254i, u26Var.f411254i) && oy0.f.a(this.f411255m, u26Var.f411255m) && oy0.f.a(this.f411256n, u26Var.f411256n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411249d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f411250e);
            String str2 = this.f411251f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f411252g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f411253h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f411254i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f411255m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f411256n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f411249d;
            int iJ = (str8 != null ? 0 + gl5.a.j(1, str8) : 0) + gl5.a.e(2, this.f411250e);
            String str9 = this.f411251f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f411252g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f411253h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f411254i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            String str13 = this.f411255m;
            if (str13 != null) {
                iJ += gl5.a.j(7, str13);
            }
            String str14 = this.f411256n;
            return str14 != null ? iJ + gl5.a.j(8, str14) : iJ;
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
        u26 u26Var = (u26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u26Var.f411249d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u26Var.f411250e = aVar3.g(iIntValue);
                return 0;
            case 3:
                u26Var.f411251f = aVar3.k(iIntValue);
                return 0;
            case 4:
                u26Var.f411252g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u26Var.f411253h = aVar3.k(iIntValue);
                return 0;
            case 6:
                u26Var.f411254i = aVar3.k(iIntValue);
                return 0;
            case 7:
                u26Var.f411255m = aVar3.k(iIntValue);
                return 0;
            case 8:
                u26Var.f411256n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

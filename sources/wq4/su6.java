package wq4;

/* loaded from: classes11.dex */
public class su6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410192d;

    /* renamed from: e, reason: collision with root package name */
    public String f410193e;

    /* renamed from: f, reason: collision with root package name */
    public String f410194f;

    /* renamed from: g, reason: collision with root package name */
    public String f410195g;

    /* renamed from: h, reason: collision with root package name */
    public String f410196h;

    /* renamed from: i, reason: collision with root package name */
    public String f410197i;

    /* renamed from: m, reason: collision with root package name */
    public String f410198m;

    /* renamed from: n, reason: collision with root package name */
    public String f410199n;

    /* renamed from: o, reason: collision with root package name */
    public String f410200o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof su6)) {
            return false;
        }
        su6 su6Var = (su6) fVar;
        return oy0.f.a(this.f410192d, su6Var.f410192d) && oy0.f.a(this.f410193e, su6Var.f410193e) && oy0.f.a(this.f410194f, su6Var.f410194f) && oy0.f.a(this.f410195g, su6Var.f410195g) && oy0.f.a(this.f410196h, su6Var.f410196h) && oy0.f.a(this.f410197i, su6Var.f410197i) && oy0.f.a(this.f410198m, su6Var.f410198m) && oy0.f.a(this.f410199n, su6Var.f410199n) && oy0.f.a(this.f410200o, su6Var.f410200o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410192d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410193e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410194f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410195g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f410196h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f410197i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f410198m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f410199n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f410200o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f410192d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f410193e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f410194f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f410195g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f410196h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f410197i;
            if (str15 != null) {
                iJ += gl5.a.j(6, str15);
            }
            String str16 = this.f410198m;
            if (str16 != null) {
                iJ += gl5.a.j(7, str16);
            }
            String str17 = this.f410199n;
            if (str17 != null) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f410200o;
            return str18 != null ? iJ + gl5.a.j(9, str18) : iJ;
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
        su6 su6Var = (su6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                su6Var.f410192d = aVar3.k(iIntValue);
                return 0;
            case 2:
                su6Var.f410193e = aVar3.k(iIntValue);
                return 0;
            case 3:
                su6Var.f410194f = aVar3.k(iIntValue);
                return 0;
            case 4:
                su6Var.f410195g = aVar3.k(iIntValue);
                return 0;
            case 5:
                su6Var.f410196h = aVar3.k(iIntValue);
                return 0;
            case 6:
                su6Var.f410197i = aVar3.k(iIntValue);
                return 0;
            case 7:
                su6Var.f410198m = aVar3.k(iIntValue);
                return 0;
            case 8:
                su6Var.f410199n = aVar3.k(iIntValue);
                return 0;
            case 9:
                su6Var.f410200o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

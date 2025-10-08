package wq4;

/* loaded from: classes7.dex */
public class fo4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399248d;

    /* renamed from: e, reason: collision with root package name */
    public String f399249e;

    /* renamed from: f, reason: collision with root package name */
    public String f399250f;

    /* renamed from: g, reason: collision with root package name */
    public String f399251g;

    /* renamed from: h, reason: collision with root package name */
    public String f399252h;

    /* renamed from: i, reason: collision with root package name */
    public int f399253i;

    /* renamed from: m, reason: collision with root package name */
    public String f399254m;

    /* renamed from: n, reason: collision with root package name */
    public String f399255n;

    /* renamed from: o, reason: collision with root package name */
    public String f399256o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fo4)) {
            return false;
        }
        fo4 fo4Var = (fo4) fVar;
        return oy0.f.a(this.f399248d, fo4Var.f399248d) && oy0.f.a(this.f399249e, fo4Var.f399249e) && oy0.f.a(this.f399250f, fo4Var.f399250f) && oy0.f.a(this.f399251g, fo4Var.f399251g) && oy0.f.a(this.f399252h, fo4Var.f399252h) && oy0.f.a(Integer.valueOf(this.f399253i), Integer.valueOf(fo4Var.f399253i)) && oy0.f.a(this.f399254m, fo4Var.f399254m) && oy0.f.a(this.f399255n, fo4Var.f399255n) && oy0.f.a(this.f399256o, fo4Var.f399256o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399248d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399249e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399250f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f399251g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f399252h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f399253i);
            String str6 = this.f399254m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f399255n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f399256o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f399248d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f399249e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f399250f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f399251g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f399252h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            int iE = iJ + gl5.a.e(6, this.f399253i);
            String str14 = this.f399254m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f399255n;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f399256o;
            return str16 != null ? iE + gl5.a.j(9, str16) : iE;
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
        fo4 fo4Var = (fo4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fo4Var.f399248d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fo4Var.f399249e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fo4Var.f399250f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fo4Var.f399251g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fo4Var.f399252h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fo4Var.f399253i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fo4Var.f399254m = aVar3.k(iIntValue);
                return 0;
            case 8:
                fo4Var.f399255n = aVar3.k(iIntValue);
                return 0;
            case 9:
                fo4Var.f399256o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

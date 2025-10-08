package wq4;

/* loaded from: classes8.dex */
public class le0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403991d;

    /* renamed from: e, reason: collision with root package name */
    public int f403992e;

    /* renamed from: f, reason: collision with root package name */
    public String f403993f;

    /* renamed from: g, reason: collision with root package name */
    public String f403994g;

    /* renamed from: h, reason: collision with root package name */
    public String f403995h;

    /* renamed from: i, reason: collision with root package name */
    public String f403996i;

    /* renamed from: m, reason: collision with root package name */
    public int f403997m;

    /* renamed from: n, reason: collision with root package name */
    public String f403998n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof le0)) {
            return false;
        }
        le0 le0Var = (le0) fVar;
        return oy0.f.a(this.f403991d, le0Var.f403991d) && oy0.f.a(Integer.valueOf(this.f403992e), Integer.valueOf(le0Var.f403992e)) && oy0.f.a(this.f403993f, le0Var.f403993f) && oy0.f.a(this.f403994g, le0Var.f403994g) && oy0.f.a(this.f403995h, le0Var.f403995h) && oy0.f.a(this.f403996i, le0Var.f403996i) && oy0.f.a(Integer.valueOf(this.f403997m), Integer.valueOf(le0Var.f403997m)) && oy0.f.a(this.f403998n, le0Var.f403998n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403991d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403992e);
            String str2 = this.f403993f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403994g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f403995h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f403996i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f403997m);
            String str6 = this.f403998n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f403991d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f403992e);
            String str8 = this.f403993f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f403994g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f403995h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            String str11 = this.f403996i;
            if (str11 != null) {
                iJ += gl5.a.j(6, str11);
            }
            int iE = iJ + gl5.a.e(7, this.f403997m);
            String str12 = this.f403998n;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        le0 le0Var = (le0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                le0Var.f403991d = aVar3.k(iIntValue);
                return 0;
            case 2:
                le0Var.f403992e = aVar3.g(iIntValue);
                return 0;
            case 3:
                le0Var.f403993f = aVar3.k(iIntValue);
                return 0;
            case 4:
                le0Var.f403994g = aVar3.k(iIntValue);
                return 0;
            case 5:
                le0Var.f403995h = aVar3.k(iIntValue);
                return 0;
            case 6:
                le0Var.f403996i = aVar3.k(iIntValue);
                return 0;
            case 7:
                le0Var.f403997m = aVar3.g(iIntValue);
                return 0;
            case 8:
                le0Var.f403998n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package wq4;

/* loaded from: classes10.dex */
public class x1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413902d;

    /* renamed from: e, reason: collision with root package name */
    public String f413903e;

    /* renamed from: f, reason: collision with root package name */
    public String f413904f;

    /* renamed from: g, reason: collision with root package name */
    public String f413905g;

    /* renamed from: h, reason: collision with root package name */
    public String f413906h;

    /* renamed from: i, reason: collision with root package name */
    public String f413907i;

    /* renamed from: m, reason: collision with root package name */
    public String f413908m;

    /* renamed from: n, reason: collision with root package name */
    public int f413909n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) fVar;
        return oy0.f.a(this.f413902d, x1Var.f413902d) && oy0.f.a(this.f413903e, x1Var.f413903e) && oy0.f.a(this.f413904f, x1Var.f413904f) && oy0.f.a(this.f413905g, x1Var.f413905g) && oy0.f.a(this.f413906h, x1Var.f413906h) && oy0.f.a(this.f413907i, x1Var.f413907i) && oy0.f.a(this.f413908m, x1Var.f413908m) && oy0.f.a(Integer.valueOf(this.f413909n), Integer.valueOf(x1Var.f413909n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413902d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413903e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f413904f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f413905g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f413906h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f413907i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f413908m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f413909n);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f413902d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f413903e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f413904f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f413905g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f413906h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f413907i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f413908m;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            return iJ + gl5.a.e(8, this.f413909n);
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
        x1 x1Var = (x1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x1Var.f413902d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x1Var.f413903e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x1Var.f413904f = aVar3.k(iIntValue);
                return 0;
            case 4:
                x1Var.f413905g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x1Var.f413906h = aVar3.k(iIntValue);
                return 0;
            case 6:
                x1Var.f413907i = aVar3.k(iIntValue);
                return 0;
            case 7:
                x1Var.f413908m = aVar3.k(iIntValue);
                return 0;
            case 8:
                x1Var.f413909n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package wq4;

/* loaded from: classes10.dex */
public class no3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405856d;

    /* renamed from: e, reason: collision with root package name */
    public String f405857e;

    /* renamed from: f, reason: collision with root package name */
    public String f405858f;

    /* renamed from: g, reason: collision with root package name */
    public String f405859g;

    /* renamed from: h, reason: collision with root package name */
    public String f405860h;

    /* renamed from: i, reason: collision with root package name */
    public String f405861i;

    /* renamed from: m, reason: collision with root package name */
    public String f405862m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof no3)) {
            return false;
        }
        no3 no3Var = (no3) fVar;
        return oy0.f.a(this.f405856d, no3Var.f405856d) && oy0.f.a(this.f405857e, no3Var.f405857e) && oy0.f.a(this.f405858f, no3Var.f405858f) && oy0.f.a(this.f405859g, no3Var.f405859g) && oy0.f.a(this.f405860h, no3Var.f405860h) && oy0.f.a(this.f405861i, no3Var.f405861i) && oy0.f.a(this.f405862m, no3Var.f405862m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405856d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405857e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405858f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405859g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405860h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f405861i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f405862m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f405856d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f405857e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f405858f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f405859g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f405860h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f405861i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f405862m;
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
        no3 no3Var = (no3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                no3Var.f405856d = aVar3.k(iIntValue);
                return 0;
            case 2:
                no3Var.f405857e = aVar3.k(iIntValue);
                return 0;
            case 3:
                no3Var.f405858f = aVar3.k(iIntValue);
                return 0;
            case 4:
                no3Var.f405859g = aVar3.k(iIntValue);
                return 0;
            case 5:
                no3Var.f405860h = aVar3.k(iIntValue);
                return 0;
            case 6:
                no3Var.f405861i = aVar3.k(iIntValue);
                return 0;
            case 7:
                no3Var.f405862m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

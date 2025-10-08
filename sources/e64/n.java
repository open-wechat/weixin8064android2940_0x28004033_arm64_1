package e64;

/* loaded from: classes9.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219236d;

    /* renamed from: e, reason: collision with root package name */
    public String f219237e;

    /* renamed from: f, reason: collision with root package name */
    public String f219238f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f219239g;

    /* renamed from: h, reason: collision with root package name */
    public double f219240h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f219241i;

    /* renamed from: m, reason: collision with root package name */
    public String f219242m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(this.f219236d, nVar.f219236d) && oy0.f.a(this.f219237e, nVar.f219237e) && oy0.f.a(this.f219238f, nVar.f219238f) && oy0.f.a(Boolean.valueOf(this.f219239g), Boolean.valueOf(nVar.f219239g)) && oy0.f.a(Double.valueOf(this.f219240h), Double.valueOf(nVar.f219240h)) && oy0.f.a(Boolean.valueOf(this.f219241i), Boolean.valueOf(nVar.f219241i)) && oy0.f.a(this.f219242m, nVar.f219242m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219236d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219237e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219238f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f219239g);
            aVar.c(5, this.f219240h);
            aVar.a(6, this.f219241i);
            String str4 = this.f219242m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f219236d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f219237e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f219238f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iA = iJ + gl5.a.a(4, this.f219239g) + gl5.a.c(5, this.f219240h) + gl5.a.a(6, this.f219241i);
            String str8 = this.f219242m;
            return str8 != null ? iA + gl5.a.j(7, str8) : iA;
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
        n nVar = (n) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nVar.f219236d = aVar3.k(iIntValue);
                return 0;
            case 2:
                nVar.f219237e = aVar3.k(iIntValue);
                return 0;
            case 3:
                nVar.f219238f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nVar.f219239g = aVar3.c(iIntValue);
                return 0;
            case 5:
                nVar.f219240h = aVar3.e(iIntValue);
                return 0;
            case 6:
                nVar.f219241i = aVar3.c(iIntValue);
                return 0;
            case 7:
                nVar.f219242m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package wq4;

/* loaded from: classes2.dex */
public class eo extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398335d;

    /* renamed from: e, reason: collision with root package name */
    public String f398336e;

    /* renamed from: f, reason: collision with root package name */
    public String f398337f;

    /* renamed from: g, reason: collision with root package name */
    public String f398338g;

    /* renamed from: h, reason: collision with root package name */
    public int f398339h;

    /* renamed from: i, reason: collision with root package name */
    public String f398340i;

    /* renamed from: m, reason: collision with root package name */
    public int f398341m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eo)) {
            return false;
        }
        eo eoVar = (eo) fVar;
        return oy0.f.a(this.f398335d, eoVar.f398335d) && oy0.f.a(this.f398336e, eoVar.f398336e) && oy0.f.a(this.f398337f, eoVar.f398337f) && oy0.f.a(this.f398338g, eoVar.f398338g) && oy0.f.a(Integer.valueOf(this.f398339h), Integer.valueOf(eoVar.f398339h)) && oy0.f.a(this.f398340i, eoVar.f398340i) && oy0.f.a(Integer.valueOf(this.f398341m), Integer.valueOf(eoVar.f398341m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398335d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398336e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398337f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398338g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f398339h);
            String str5 = this.f398340i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f398341m);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f398335d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f398336e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f398337f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f398338g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f398339h);
            String str10 = this.f398340i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f398341m);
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
        eo eoVar = (eo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                eoVar.f398335d = aVar3.k(iIntValue);
                return 0;
            case 2:
                eoVar.f398336e = aVar3.k(iIntValue);
                return 0;
            case 3:
                eoVar.f398337f = aVar3.k(iIntValue);
                return 0;
            case 4:
                eoVar.f398338g = aVar3.k(iIntValue);
                return 0;
            case 5:
                eoVar.f398339h = aVar3.g(iIntValue);
                return 0;
            case 6:
                eoVar.f398340i = aVar3.k(iIntValue);
                return 0;
            case 7:
                eoVar.f398341m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

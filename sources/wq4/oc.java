package wq4;

/* loaded from: classes4.dex */
public class oc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406437d;

    /* renamed from: e, reason: collision with root package name */
    public String f406438e;

    /* renamed from: f, reason: collision with root package name */
    public String f406439f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f406440g;

    /* renamed from: h, reason: collision with root package name */
    public String f406441h;

    /* renamed from: i, reason: collision with root package name */
    public String f406442i;

    /* renamed from: m, reason: collision with root package name */
    public String f406443m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oc)) {
            return false;
        }
        oc ocVar = (oc) fVar;
        return oy0.f.a(this.f406437d, ocVar.f406437d) && oy0.f.a(this.f406438e, ocVar.f406438e) && oy0.f.a(this.f406439f, ocVar.f406439f) && oy0.f.a(Boolean.valueOf(this.f406440g), Boolean.valueOf(ocVar.f406440g)) && oy0.f.a(this.f406441h, ocVar.f406441h) && oy0.f.a(this.f406442i, ocVar.f406442i) && oy0.f.a(this.f406443m, ocVar.f406443m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406437d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406438e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406439f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f406440g);
            String str4 = this.f406441h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f406442i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f406443m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f406437d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f406438e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f406439f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            int iA = iJ + gl5.a.a(4, this.f406440g);
            String str10 = this.f406441h;
            if (str10 != null) {
                iA += gl5.a.j(5, str10);
            }
            String str11 = this.f406442i;
            if (str11 != null) {
                iA += gl5.a.j(6, str11);
            }
            String str12 = this.f406443m;
            return str12 != null ? iA + gl5.a.j(7, str12) : iA;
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
        oc ocVar = (oc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ocVar.f406437d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ocVar.f406438e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ocVar.f406439f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ocVar.f406440g = aVar3.c(iIntValue);
                return 0;
            case 5:
                ocVar.f406441h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ocVar.f406442i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ocVar.f406443m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

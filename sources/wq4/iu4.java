package wq4;

/* loaded from: classes8.dex */
public class iu4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401878d;

    /* renamed from: e, reason: collision with root package name */
    public int f401879e;

    /* renamed from: f, reason: collision with root package name */
    public String f401880f;

    /* renamed from: g, reason: collision with root package name */
    public String f401881g;

    /* renamed from: h, reason: collision with root package name */
    public String f401882h;

    /* renamed from: i, reason: collision with root package name */
    public String f401883i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iu4)) {
            return false;
        }
        iu4 iu4Var = (iu4) fVar;
        return oy0.f.a(this.f401878d, iu4Var.f401878d) && oy0.f.a(Integer.valueOf(this.f401879e), Integer.valueOf(iu4Var.f401879e)) && oy0.f.a(this.f401880f, iu4Var.f401880f) && oy0.f.a(this.f401881g, iu4Var.f401881g) && oy0.f.a(this.f401882h, iu4Var.f401882h) && oy0.f.a(this.f401883i, iu4Var.f401883i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401878d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401879e);
            String str2 = this.f401880f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401881g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401882h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401883i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f401878d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f401879e);
            String str7 = this.f401880f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f401881g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f401882h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            String str10 = this.f401883i;
            return str10 != null ? iJ + gl5.a.j(6, str10) : iJ;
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
        iu4 iu4Var = (iu4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                iu4Var.f401878d = aVar3.k(iIntValue);
                return 0;
            case 2:
                iu4Var.f401879e = aVar3.g(iIntValue);
                return 0;
            case 3:
                iu4Var.f401880f = aVar3.k(iIntValue);
                return 0;
            case 4:
                iu4Var.f401881g = aVar3.k(iIntValue);
                return 0;
            case 5:
                iu4Var.f401882h = aVar3.k(iIntValue);
                return 0;
            case 6:
                iu4Var.f401883i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

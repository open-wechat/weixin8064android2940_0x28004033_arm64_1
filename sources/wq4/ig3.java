package wq4;

/* loaded from: classes7.dex */
public class ig3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401565d;

    /* renamed from: e, reason: collision with root package name */
    public int f401566e;

    /* renamed from: f, reason: collision with root package name */
    public int f401567f;

    /* renamed from: g, reason: collision with root package name */
    public String f401568g;

    /* renamed from: h, reason: collision with root package name */
    public String f401569h;

    /* renamed from: i, reason: collision with root package name */
    public String f401570i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ig3)) {
            return false;
        }
        ig3 ig3Var = (ig3) fVar;
        return oy0.f.a(this.f401565d, ig3Var.f401565d) && oy0.f.a(Integer.valueOf(this.f401566e), Integer.valueOf(ig3Var.f401566e)) && oy0.f.a(Integer.valueOf(this.f401567f), Integer.valueOf(ig3Var.f401567f)) && oy0.f.a(this.f401568g, ig3Var.f401568g) && oy0.f.a(this.f401569h, ig3Var.f401569h) && oy0.f.a(this.f401570i, ig3Var.f401570i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401565d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401566e);
            aVar.e(3, this.f401567f);
            String str2 = this.f401568g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401569h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401570i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f401565d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f401566e) + gl5.a.e(3, this.f401567f);
            String str6 = this.f401568g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            String str7 = this.f401569h;
            if (str7 != null) {
                iJ += gl5.a.j(5, str7);
            }
            String str8 = this.f401570i;
            return str8 != null ? iJ + gl5.a.j(6, str8) : iJ;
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
        ig3 ig3Var = (ig3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ig3Var.f401565d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ig3Var.f401566e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ig3Var.f401567f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ig3Var.f401568g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ig3Var.f401569h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ig3Var.f401570i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

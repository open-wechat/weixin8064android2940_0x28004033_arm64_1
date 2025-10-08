package wq4;

/* loaded from: classes10.dex */
public class kt3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403433d;

    /* renamed from: e, reason: collision with root package name */
    public int f403434e;

    /* renamed from: f, reason: collision with root package name */
    public String f403435f;

    /* renamed from: g, reason: collision with root package name */
    public String f403436g;

    /* renamed from: h, reason: collision with root package name */
    public String f403437h;

    /* renamed from: i, reason: collision with root package name */
    public String f403438i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kt3)) {
            return false;
        }
        kt3 kt3Var = (kt3) fVar;
        return oy0.f.a(this.f403433d, kt3Var.f403433d) && oy0.f.a(Integer.valueOf(this.f403434e), Integer.valueOf(kt3Var.f403434e)) && oy0.f.a(this.f403435f, kt3Var.f403435f) && oy0.f.a(this.f403436g, kt3Var.f403436g) && oy0.f.a(this.f403437h, kt3Var.f403437h) && oy0.f.a(this.f403438i, kt3Var.f403438i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403433d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403434e);
            String str2 = this.f403435f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f403436g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f403437h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f403438i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f403433d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f403434e);
            String str7 = this.f403435f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f403436g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f403437h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            String str10 = this.f403438i;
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
        kt3 kt3Var = (kt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kt3Var.f403433d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kt3Var.f403434e = aVar3.g(iIntValue);
                return 0;
            case 3:
                kt3Var.f403435f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kt3Var.f403436g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kt3Var.f403437h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kt3Var.f403438i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

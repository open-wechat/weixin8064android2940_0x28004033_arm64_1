package wq4;

/* loaded from: classes4.dex */
public class oo4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406699d;

    /* renamed from: e, reason: collision with root package name */
    public String f406700e = "WGS84";

    /* renamed from: f, reason: collision with root package name */
    public double f406701f;

    /* renamed from: g, reason: collision with root package name */
    public double f406702g;

    /* renamed from: h, reason: collision with root package name */
    public double f406703h;

    /* renamed from: i, reason: collision with root package name */
    public int f406704i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oo4)) {
            return false;
        }
        oo4 oo4Var = (oo4) fVar;
        return oy0.f.a(this.f406699d, oo4Var.f406699d) && oy0.f.a(this.f406700e, oo4Var.f406700e) && oy0.f.a(Double.valueOf(this.f406701f), Double.valueOf(oo4Var.f406701f)) && oy0.f.a(Double.valueOf(this.f406702g), Double.valueOf(oo4Var.f406702g)) && oy0.f.a(Double.valueOf(this.f406703h), Double.valueOf(oo4Var.f406703h)) && oy0.f.a(Integer.valueOf(this.f406704i), Integer.valueOf(oo4Var.f406704i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406699d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406700e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.c(3, this.f406701f);
            aVar.c(4, this.f406702g);
            aVar.c(5, this.f406703h);
            aVar.e(6, this.f406704i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f406699d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f406700e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.c(3, this.f406701f) + gl5.a.c(4, this.f406702g) + gl5.a.c(5, this.f406703h) + gl5.a.e(6, this.f406704i);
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
        oo4 oo4Var = (oo4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oo4Var.f406699d = aVar3.k(iIntValue);
                return 0;
            case 2:
                oo4Var.f406700e = aVar3.k(iIntValue);
                return 0;
            case 3:
                oo4Var.f406701f = aVar3.e(iIntValue);
                return 0;
            case 4:
                oo4Var.f406702g = aVar3.e(iIntValue);
                return 0;
            case 5:
                oo4Var.f406703h = aVar3.e(iIntValue);
                return 0;
            case 6:
                oo4Var.f406704i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

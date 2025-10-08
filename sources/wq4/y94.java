package wq4;

/* loaded from: classes7.dex */
public class y94 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415011d;

    /* renamed from: e, reason: collision with root package name */
    public String f415012e;

    /* renamed from: f, reason: collision with root package name */
    public String f415013f;

    /* renamed from: g, reason: collision with root package name */
    public int f415014g;

    /* renamed from: h, reason: collision with root package name */
    public String f415015h;

    /* renamed from: i, reason: collision with root package name */
    public int f415016i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y94)) {
            return false;
        }
        y94 y94Var = (y94) fVar;
        return oy0.f.a(Integer.valueOf(this.f415011d), Integer.valueOf(y94Var.f415011d)) && oy0.f.a(this.f415012e, y94Var.f415012e) && oy0.f.a(this.f415013f, y94Var.f415013f) && oy0.f.a(Integer.valueOf(this.f415014g), Integer.valueOf(y94Var.f415014g)) && oy0.f.a(this.f415015h, y94Var.f415015h) && oy0.f.a(Integer.valueOf(this.f415016i), Integer.valueOf(y94Var.f415016i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415011d);
            String str = this.f415012e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415013f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f415014g);
            String str3 = this.f415015h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f415016i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415011d) + 0;
            String str4 = this.f415012e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f415013f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iE2 = iE + gl5.a.e(4, this.f415014g);
            String str6 = this.f415015h;
            if (str6 != null) {
                iE2 += gl5.a.j(5, str6);
            }
            return iE2 + gl5.a.e(6, this.f415016i);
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
        y94 y94Var = (y94) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y94Var.f415011d = aVar3.g(iIntValue);
                return 0;
            case 2:
                y94Var.f415012e = aVar3.k(iIntValue);
                return 0;
            case 3:
                y94Var.f415013f = aVar3.k(iIntValue);
                return 0;
            case 4:
                y94Var.f415014g = aVar3.g(iIntValue);
                return 0;
            case 5:
                y94Var.f415015h = aVar3.k(iIntValue);
                return 0;
            case 6:
                y94Var.f415016i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

package wq4;

/* loaded from: classes7.dex */
public class iv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401899d;

    /* renamed from: e, reason: collision with root package name */
    public int f401900e;

    /* renamed from: f, reason: collision with root package name */
    public int f401901f;

    /* renamed from: g, reason: collision with root package name */
    public String f401902g;

    /* renamed from: h, reason: collision with root package name */
    public String f401903h;

    /* renamed from: i, reason: collision with root package name */
    public String f401904i;

    /* renamed from: m, reason: collision with root package name */
    public String f401905m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iv2)) {
            return false;
        }
        iv2 iv2Var = (iv2) fVar;
        return oy0.f.a(this.f401899d, iv2Var.f401899d) && oy0.f.a(Integer.valueOf(this.f401900e), Integer.valueOf(iv2Var.f401900e)) && oy0.f.a(Integer.valueOf(this.f401901f), Integer.valueOf(iv2Var.f401901f)) && oy0.f.a(this.f401902g, iv2Var.f401902g) && oy0.f.a(this.f401903h, iv2Var.f401903h) && oy0.f.a(this.f401904i, iv2Var.f401904i) && oy0.f.a(this.f401905m, iv2Var.f401905m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401899d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401900e);
            aVar.e(3, this.f401901f);
            String str2 = this.f401902g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401903h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401904i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f401905m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f401899d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f401900e) + gl5.a.e(3, this.f401901f);
            String str7 = this.f401902g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f401903h;
            if (str8 != null) {
                iJ += gl5.a.j(5, str8);
            }
            String str9 = this.f401904i;
            if (str9 != null) {
                iJ += gl5.a.j(6, str9);
            }
            String str10 = this.f401905m;
            return str10 != null ? iJ + gl5.a.j(7, str10) : iJ;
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
        iv2 iv2Var = (iv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                iv2Var.f401899d = aVar3.k(iIntValue);
                return 0;
            case 2:
                iv2Var.f401900e = aVar3.g(iIntValue);
                return 0;
            case 3:
                iv2Var.f401901f = aVar3.g(iIntValue);
                return 0;
            case 4:
                iv2Var.f401902g = aVar3.k(iIntValue);
                return 0;
            case 5:
                iv2Var.f401903h = aVar3.k(iIntValue);
                return 0;
            case 6:
                iv2Var.f401904i = aVar3.k(iIntValue);
                return 0;
            case 7:
                iv2Var.f401905m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

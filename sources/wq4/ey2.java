package wq4;

/* loaded from: classes4.dex */
public class ey2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398613d;

    /* renamed from: e, reason: collision with root package name */
    public String f398614e;

    /* renamed from: f, reason: collision with root package name */
    public int f398615f;

    /* renamed from: g, reason: collision with root package name */
    public int f398616g;

    /* renamed from: h, reason: collision with root package name */
    public String f398617h;

    /* renamed from: i, reason: collision with root package name */
    public int f398618i;

    /* renamed from: m, reason: collision with root package name */
    public String f398619m;

    /* renamed from: n, reason: collision with root package name */
    public int f398620n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ey2)) {
            return false;
        }
        ey2 ey2Var = (ey2) fVar;
        return oy0.f.a(this.f398613d, ey2Var.f398613d) && oy0.f.a(this.f398614e, ey2Var.f398614e) && oy0.f.a(Integer.valueOf(this.f398615f), Integer.valueOf(ey2Var.f398615f)) && oy0.f.a(Integer.valueOf(this.f398616g), Integer.valueOf(ey2Var.f398616g)) && oy0.f.a(this.f398617h, ey2Var.f398617h) && oy0.f.a(Integer.valueOf(this.f398618i), Integer.valueOf(ey2Var.f398618i)) && oy0.f.a(this.f398619m, ey2Var.f398619m) && oy0.f.a(Integer.valueOf(this.f398620n), Integer.valueOf(ey2Var.f398620n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398613d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398614e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f398615f);
            aVar.e(4, this.f398616g);
            String str3 = this.f398617h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f398618i);
            String str4 = this.f398619m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f398620n);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398613d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398614e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f398615f) + gl5.a.e(4, this.f398616g);
            String str7 = this.f398617h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iE2 = iE + gl5.a.e(6, this.f398618i);
            String str8 = this.f398619m;
            if (str8 != null) {
                iE2 += gl5.a.j(7, str8);
            }
            return iE2 + gl5.a.e(8, this.f398620n);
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
        ey2 ey2Var = (ey2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ey2Var.f398613d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ey2Var.f398614e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ey2Var.f398615f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ey2Var.f398616g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ey2Var.f398617h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ey2Var.f398618i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ey2Var.f398619m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ey2Var.f398620n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

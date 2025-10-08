package wq4;

/* loaded from: classes7.dex */
public class kn4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403283d;

    /* renamed from: e, reason: collision with root package name */
    public int f403284e;

    /* renamed from: f, reason: collision with root package name */
    public int f403285f;

    /* renamed from: g, reason: collision with root package name */
    public int f403286g;

    /* renamed from: h, reason: collision with root package name */
    public String f403287h;

    /* renamed from: i, reason: collision with root package name */
    public int f403288i;

    /* renamed from: m, reason: collision with root package name */
    public int f403289m;

    /* renamed from: n, reason: collision with root package name */
    public int f403290n;

    /* renamed from: o, reason: collision with root package name */
    public String f403291o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kn4)) {
            return false;
        }
        kn4 kn4Var = (kn4) fVar;
        return oy0.f.a(this.f403283d, kn4Var.f403283d) && oy0.f.a(Integer.valueOf(this.f403284e), Integer.valueOf(kn4Var.f403284e)) && oy0.f.a(Integer.valueOf(this.f403285f), Integer.valueOf(kn4Var.f403285f)) && oy0.f.a(Integer.valueOf(this.f403286g), Integer.valueOf(kn4Var.f403286g)) && oy0.f.a(this.f403287h, kn4Var.f403287h) && oy0.f.a(Integer.valueOf(this.f403288i), Integer.valueOf(kn4Var.f403288i)) && oy0.f.a(Integer.valueOf(this.f403289m), Integer.valueOf(kn4Var.f403289m)) && oy0.f.a(Integer.valueOf(this.f403290n), Integer.valueOf(kn4Var.f403290n)) && oy0.f.a(this.f403291o, kn4Var.f403291o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403283d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f403284e);
            aVar.e(3, this.f403285f);
            aVar.e(4, this.f403286g);
            String str2 = this.f403287h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f403288i);
            aVar.e(7, this.f403289m);
            aVar.e(8, this.f403290n);
            String str3 = this.f403291o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f403283d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f403284e) + gl5.a.e(3, this.f403285f) + gl5.a.e(4, this.f403286g);
            String str5 = this.f403287h;
            if (str5 != null) {
                iJ += gl5.a.j(5, str5);
            }
            int iE = iJ + gl5.a.e(6, this.f403288i) + gl5.a.e(7, this.f403289m) + gl5.a.e(8, this.f403290n);
            String str6 = this.f403291o;
            return str6 != null ? iE + gl5.a.j(9, str6) : iE;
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
        kn4 kn4Var = (kn4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kn4Var.f403283d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kn4Var.f403284e = aVar3.g(iIntValue);
                return 0;
            case 3:
                kn4Var.f403285f = aVar3.g(iIntValue);
                return 0;
            case 4:
                kn4Var.f403286g = aVar3.g(iIntValue);
                return 0;
            case 5:
                kn4Var.f403287h = aVar3.k(iIntValue);
                return 0;
            case 6:
                kn4Var.f403288i = aVar3.g(iIntValue);
                return 0;
            case 7:
                kn4Var.f403289m = aVar3.g(iIntValue);
                return 0;
            case 8:
                kn4Var.f403290n = aVar3.g(iIntValue);
                return 0;
            case 9:
                kn4Var.f403291o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

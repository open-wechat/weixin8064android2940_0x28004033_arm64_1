package wq4;

/* loaded from: classes8.dex */
public class kx2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403530d;

    /* renamed from: e, reason: collision with root package name */
    public String f403531e;

    /* renamed from: f, reason: collision with root package name */
    public String f403532f;

    /* renamed from: g, reason: collision with root package name */
    public String f403533g;

    /* renamed from: h, reason: collision with root package name */
    public int f403534h;

    /* renamed from: i, reason: collision with root package name */
    public int f403535i;

    /* renamed from: m, reason: collision with root package name */
    public String f403536m;

    /* renamed from: n, reason: collision with root package name */
    public int f403537n;

    /* renamed from: o, reason: collision with root package name */
    public String f403538o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kx2)) {
            return false;
        }
        kx2 kx2Var = (kx2) fVar;
        return oy0.f.a(this.f403530d, kx2Var.f403530d) && oy0.f.a(this.f403531e, kx2Var.f403531e) && oy0.f.a(this.f403532f, kx2Var.f403532f) && oy0.f.a(this.f403533g, kx2Var.f403533g) && oy0.f.a(Integer.valueOf(this.f403534h), Integer.valueOf(kx2Var.f403534h)) && oy0.f.a(Integer.valueOf(this.f403535i), Integer.valueOf(kx2Var.f403535i)) && oy0.f.a(this.f403536m, kx2Var.f403536m) && oy0.f.a(Integer.valueOf(this.f403537n), Integer.valueOf(kx2Var.f403537n)) && oy0.f.a(this.f403538o, kx2Var.f403538o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403530d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403531e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403532f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403533g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f403534h);
            aVar.e(6, this.f403535i);
            String str5 = this.f403536m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f403537n);
            String str6 = this.f403538o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f403530d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f403531e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f403532f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f403533g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            int iE = iJ + gl5.a.e(5, this.f403534h) + gl5.a.e(6, this.f403535i);
            String str11 = this.f403536m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            int iE2 = iE + gl5.a.e(8, this.f403537n);
            String str12 = this.f403538o;
            return str12 != null ? iE2 + gl5.a.j(9, str12) : iE2;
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
        kx2 kx2Var = (kx2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kx2Var.f403530d = aVar3.k(iIntValue);
                return 0;
            case 2:
                kx2Var.f403531e = aVar3.k(iIntValue);
                return 0;
            case 3:
                kx2Var.f403532f = aVar3.k(iIntValue);
                return 0;
            case 4:
                kx2Var.f403533g = aVar3.k(iIntValue);
                return 0;
            case 5:
                kx2Var.f403534h = aVar3.g(iIntValue);
                return 0;
            case 6:
                kx2Var.f403535i = aVar3.g(iIntValue);
                return 0;
            case 7:
                kx2Var.f403536m = aVar3.k(iIntValue);
                return 0;
            case 8:
                kx2Var.f403537n = aVar3.g(iIntValue);
                return 0;
            case 9:
                kx2Var.f403538o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

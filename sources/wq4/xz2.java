package wq4;

/* loaded from: classes7.dex */
public class xz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414754d;

    /* renamed from: e, reason: collision with root package name */
    public int f414755e;

    /* renamed from: f, reason: collision with root package name */
    public int f414756f;

    /* renamed from: g, reason: collision with root package name */
    public int f414757g;

    /* renamed from: h, reason: collision with root package name */
    public int f414758h;

    /* renamed from: i, reason: collision with root package name */
    public String f414759i;

    /* renamed from: m, reason: collision with root package name */
    public String f414760m;

    /* renamed from: n, reason: collision with root package name */
    public String f414761n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xz2)) {
            return false;
        }
        xz2 xz2Var = (xz2) fVar;
        return oy0.f.a(this.f414754d, xz2Var.f414754d) && oy0.f.a(Integer.valueOf(this.f414755e), Integer.valueOf(xz2Var.f414755e)) && oy0.f.a(Integer.valueOf(this.f414756f), Integer.valueOf(xz2Var.f414756f)) && oy0.f.a(Integer.valueOf(this.f414757g), Integer.valueOf(xz2Var.f414757g)) && oy0.f.a(Integer.valueOf(this.f414758h), Integer.valueOf(xz2Var.f414758h)) && oy0.f.a(this.f414759i, xz2Var.f414759i) && oy0.f.a(this.f414760m, xz2Var.f414760m) && oy0.f.a(this.f414761n, xz2Var.f414761n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414754d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f414755e);
            aVar.e(3, this.f414756f);
            aVar.e(4, this.f414757g);
            aVar.e(5, this.f414758h);
            String str2 = this.f414759i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f414760m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f414761n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f414754d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f414755e) + gl5.a.e(3, this.f414756f) + gl5.a.e(4, this.f414757g) + gl5.a.e(5, this.f414758h);
            String str6 = this.f414759i;
            if (str6 != null) {
                iJ += gl5.a.j(6, str6);
            }
            String str7 = this.f414760m;
            if (str7 != null) {
                iJ += gl5.a.j(7, str7);
            }
            String str8 = this.f414761n;
            return str8 != null ? iJ + gl5.a.j(8, str8) : iJ;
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
        xz2 xz2Var = (xz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xz2Var.f414754d = aVar3.k(iIntValue);
                return 0;
            case 2:
                xz2Var.f414755e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xz2Var.f414756f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xz2Var.f414757g = aVar3.g(iIntValue);
                return 0;
            case 5:
                xz2Var.f414758h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xz2Var.f414759i = aVar3.k(iIntValue);
                return 0;
            case 7:
                xz2Var.f414760m = aVar3.k(iIntValue);
                return 0;
            case 8:
                xz2Var.f414761n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

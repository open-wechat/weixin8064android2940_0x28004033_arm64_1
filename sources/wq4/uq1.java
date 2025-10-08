package wq4;

/* loaded from: classes9.dex */
public class uq1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411870d;

    /* renamed from: e, reason: collision with root package name */
    public String f411871e;

    /* renamed from: f, reason: collision with root package name */
    public String f411872f;

    /* renamed from: g, reason: collision with root package name */
    public String f411873g;

    /* renamed from: h, reason: collision with root package name */
    public int f411874h;

    /* renamed from: i, reason: collision with root package name */
    public String f411875i;

    /* renamed from: m, reason: collision with root package name */
    public int f411876m;

    /* renamed from: n, reason: collision with root package name */
    public int f411877n;

    /* renamed from: o, reason: collision with root package name */
    public int f411878o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uq1)) {
            return false;
        }
        uq1 uq1Var = (uq1) fVar;
        return oy0.f.a(this.f411870d, uq1Var.f411870d) && oy0.f.a(this.f411871e, uq1Var.f411871e) && oy0.f.a(this.f411872f, uq1Var.f411872f) && oy0.f.a(this.f411873g, uq1Var.f411873g) && oy0.f.a(Integer.valueOf(this.f411874h), Integer.valueOf(uq1Var.f411874h)) && oy0.f.a(this.f411875i, uq1Var.f411875i) && oy0.f.a(Integer.valueOf(this.f411876m), Integer.valueOf(uq1Var.f411876m)) && oy0.f.a(Integer.valueOf(this.f411877n), Integer.valueOf(uq1Var.f411877n)) && oy0.f.a(Integer.valueOf(this.f411878o), Integer.valueOf(uq1Var.f411878o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411870d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411871e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411872f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f411873g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f411874h);
            String str5 = this.f411875i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f411876m);
            aVar.e(8, this.f411877n);
            aVar.e(9, this.f411878o);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f411870d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f411871e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f411872f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f411873g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f411874h);
            String str10 = this.f411875i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            return iE + gl5.a.e(7, this.f411876m) + gl5.a.e(8, this.f411877n) + gl5.a.e(9, this.f411878o);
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
        uq1 uq1Var = (uq1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uq1Var.f411870d = aVar3.k(iIntValue);
                return 0;
            case 2:
                uq1Var.f411871e = aVar3.k(iIntValue);
                return 0;
            case 3:
                uq1Var.f411872f = aVar3.k(iIntValue);
                return 0;
            case 4:
                uq1Var.f411873g = aVar3.k(iIntValue);
                return 0;
            case 5:
                uq1Var.f411874h = aVar3.g(iIntValue);
                return 0;
            case 6:
                uq1Var.f411875i = aVar3.k(iIntValue);
                return 0;
            case 7:
                uq1Var.f411876m = aVar3.g(iIntValue);
                return 0;
            case 8:
                uq1Var.f411877n = aVar3.g(iIntValue);
                return 0;
            case 9:
                uq1Var.f411878o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

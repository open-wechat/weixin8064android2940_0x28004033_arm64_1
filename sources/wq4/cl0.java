package wq4;

/* loaded from: classes4.dex */
public class cl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396531d;

    /* renamed from: e, reason: collision with root package name */
    public int f396532e;

    /* renamed from: f, reason: collision with root package name */
    public String f396533f;

    /* renamed from: g, reason: collision with root package name */
    public String f396534g;

    /* renamed from: h, reason: collision with root package name */
    public String f396535h;

    /* renamed from: i, reason: collision with root package name */
    public String f396536i;

    /* renamed from: m, reason: collision with root package name */
    public String f396537m;

    /* renamed from: n, reason: collision with root package name */
    public String f396538n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cl0)) {
            return false;
        }
        cl0 cl0Var = (cl0) fVar;
        return oy0.f.a(this.f396531d, cl0Var.f396531d) && oy0.f.a(Integer.valueOf(this.f396532e), Integer.valueOf(cl0Var.f396532e)) && oy0.f.a(this.f396533f, cl0Var.f396533f) && oy0.f.a(this.f396534g, cl0Var.f396534g) && oy0.f.a(this.f396535h, cl0Var.f396535h) && oy0.f.a(this.f396536i, cl0Var.f396536i) && oy0.f.a(this.f396537m, cl0Var.f396537m) && oy0.f.a(this.f396538n, cl0Var.f396538n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396531d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f396532e);
            String str2 = this.f396533f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396534g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f396535h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f396536i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f396537m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f396538n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f396531d;
            int iJ = (str8 != null ? 0 + gl5.a.j(1, str8) : 0) + gl5.a.e(2, this.f396532e);
            String str9 = this.f396533f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f396534g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f396535h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f396536i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            String str13 = this.f396537m;
            if (str13 != null) {
                iJ += gl5.a.j(7, str13);
            }
            String str14 = this.f396538n;
            return str14 != null ? iJ + gl5.a.j(8, str14) : iJ;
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
        cl0 cl0Var = (cl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cl0Var.f396531d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cl0Var.f396532e = aVar3.g(iIntValue);
                return 0;
            case 3:
                cl0Var.f396533f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cl0Var.f396534g = aVar3.k(iIntValue);
                return 0;
            case 5:
                cl0Var.f396535h = aVar3.k(iIntValue);
                return 0;
            case 6:
                cl0Var.f396536i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cl0Var.f396537m = aVar3.k(iIntValue);
                return 0;
            case 8:
                cl0Var.f396538n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

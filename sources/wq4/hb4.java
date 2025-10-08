package wq4;

/* loaded from: classes3.dex */
public class hb4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400707d;

    /* renamed from: e, reason: collision with root package name */
    public String f400708e;

    /* renamed from: f, reason: collision with root package name */
    public String f400709f;

    /* renamed from: g, reason: collision with root package name */
    public int f400710g;

    /* renamed from: h, reason: collision with root package name */
    public String f400711h;

    /* renamed from: i, reason: collision with root package name */
    public int f400712i;

    /* renamed from: m, reason: collision with root package name */
    public String f400713m;

    /* renamed from: n, reason: collision with root package name */
    public int f400714n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hb4)) {
            return false;
        }
        hb4 hb4Var = (hb4) fVar;
        return oy0.f.a(this.f400707d, hb4Var.f400707d) && oy0.f.a(this.f400708e, hb4Var.f400708e) && oy0.f.a(this.f400709f, hb4Var.f400709f) && oy0.f.a(Integer.valueOf(this.f400710g), Integer.valueOf(hb4Var.f400710g)) && oy0.f.a(this.f400711h, hb4Var.f400711h) && oy0.f.a(Integer.valueOf(this.f400712i), Integer.valueOf(hb4Var.f400712i)) && oy0.f.a(this.f400713m, hb4Var.f400713m) && oy0.f.a(Integer.valueOf(this.f400714n), Integer.valueOf(hb4Var.f400714n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400707d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400708e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400709f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f400710g);
            String str4 = this.f400711h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f400712i);
            String str5 = this.f400713m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f400714n);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f400707d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f400708e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f400709f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f400710g);
            String str9 = this.f400711h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            int iE2 = iE + gl5.a.e(6, this.f400712i);
            String str10 = this.f400713m;
            if (str10 != null) {
                iE2 += gl5.a.j(7, str10);
            }
            return iE2 + gl5.a.e(8, this.f400714n);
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
        hb4 hb4Var = (hb4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hb4Var.f400707d = aVar3.k(iIntValue);
                return 0;
            case 2:
                hb4Var.f400708e = aVar3.k(iIntValue);
                return 0;
            case 3:
                hb4Var.f400709f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hb4Var.f400710g = aVar3.g(iIntValue);
                return 0;
            case 5:
                hb4Var.f400711h = aVar3.k(iIntValue);
                return 0;
            case 6:
                hb4Var.f400712i = aVar3.g(iIntValue);
                return 0;
            case 7:
                hb4Var.f400713m = aVar3.k(iIntValue);
                return 0;
            case 8:
                hb4Var.f400714n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

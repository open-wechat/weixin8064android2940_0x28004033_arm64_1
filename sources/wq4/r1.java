package wq4;

/* loaded from: classes10.dex */
public class r1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f408627d;

    /* renamed from: e */
    public String f408628e;

    /* renamed from: f */
    public double f408629f;

    /* renamed from: g */
    public double f408630g;

    /* renamed from: h */
    public long f408631h;

    /* renamed from: i */
    public String f408632i;

    /* renamed from: m */
    public String f408633m;

    /* renamed from: n */
    public String f408634n;

    /* renamed from: o */
    public String f408635o;

    /* renamed from: p */
    public String f408636p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) fVar;
        return oy0.f.a(this.f408627d, r1Var.f408627d) && oy0.f.a(this.f408628e, r1Var.f408628e) && oy0.f.a(Double.valueOf(this.f408629f), Double.valueOf(r1Var.f408629f)) && oy0.f.a(Double.valueOf(this.f408630g), Double.valueOf(r1Var.f408630g)) && oy0.f.a(Long.valueOf(this.f408631h), Long.valueOf(r1Var.f408631h)) && oy0.f.a(this.f408632i, r1Var.f408632i) && oy0.f.a(this.f408633m, r1Var.f408633m) && oy0.f.a(this.f408634n, r1Var.f408634n) && oy0.f.a(this.f408635o, r1Var.f408635o) && oy0.f.a(this.f408636p, r1Var.f408636p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408627d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408628e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.c(3, this.f408629f);
            aVar.c(4, this.f408630g);
            aVar.h(5, this.f408631h);
            String str3 = this.f408632i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f408633m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f408634n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f408635o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f408636p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f408627d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f408628e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iC = iJ + gl5.a.c(3, this.f408629f) + gl5.a.c(4, this.f408630g) + gl5.a.h(5, this.f408631h);
            String str10 = this.f408632i;
            if (str10 != null) {
                iC += gl5.a.j(6, str10);
            }
            String str11 = this.f408633m;
            if (str11 != null) {
                iC += gl5.a.j(7, str11);
            }
            String str12 = this.f408634n;
            if (str12 != null) {
                iC += gl5.a.j(8, str12);
            }
            String str13 = this.f408635o;
            if (str13 != null) {
                iC += gl5.a.j(9, str13);
            }
            String str14 = this.f408636p;
            return str14 != null ? iC + gl5.a.j(10, str14) : iC;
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
        r1 r1Var = (r1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r1Var.f408627d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r1Var.f408628e = aVar3.k(iIntValue);
                return 0;
            case 3:
                r1Var.f408629f = aVar3.e(iIntValue);
                return 0;
            case 4:
                r1Var.f408630g = aVar3.e(iIntValue);
                return 0;
            case 5:
                r1Var.f408631h = aVar3.i(iIntValue);
                return 0;
            case 6:
                r1Var.f408632i = aVar3.k(iIntValue);
                return 0;
            case 7:
                r1Var.f408633m = aVar3.k(iIntValue);
                return 0;
            case 8:
                r1Var.f408634n = aVar3.k(iIntValue);
                return 0;
            case 9:
                r1Var.f408635o = aVar3.k(iIntValue);
                return 0;
            case 10:
                r1Var.f408636p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

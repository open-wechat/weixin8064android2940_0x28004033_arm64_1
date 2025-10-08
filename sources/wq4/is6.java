package wq4;

/* loaded from: classes10.dex */
public class is6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f401854d;

    /* renamed from: e */
    public String f401855e;

    /* renamed from: f */
    public int f401856f;

    /* renamed from: g */
    public String f401857g;

    /* renamed from: h */
    public String f401858h;

    /* renamed from: i */
    public String f401859i;

    /* renamed from: m */
    public String f401860m;

    /* renamed from: n */
    public String f401861n;

    /* renamed from: o */
    public String f401862o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof is6)) {
            return false;
        }
        is6 is6Var = (is6) fVar;
        return oy0.f.a(this.f401854d, is6Var.f401854d) && oy0.f.a(this.f401855e, is6Var.f401855e) && oy0.f.a(Integer.valueOf(this.f401856f), Integer.valueOf(is6Var.f401856f)) && oy0.f.a(this.f401857g, is6Var.f401857g) && oy0.f.a(this.f401858h, is6Var.f401858h) && oy0.f.a(this.f401859i, is6Var.f401859i) && oy0.f.a(this.f401860m, is6Var.f401860m) && oy0.f.a(this.f401861n, is6Var.f401861n) && oy0.f.a(this.f401862o, is6Var.f401862o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401854d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f401855e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f401856f);
            String str3 = this.f401857g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401858h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401859i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f401860m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f401861n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f401862o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f401854d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f401855e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            int iE = iJ + gl5.a.e(3, this.f401856f);
            String str11 = this.f401857g;
            if (str11 != null) {
                iE += gl5.a.j(4, str11);
            }
            String str12 = this.f401858h;
            if (str12 != null) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f401859i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f401860m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f401861n;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f401862o;
            return str16 != null ? iE + gl5.a.j(9, str16) : iE;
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
        is6 is6Var = (is6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                is6Var.f401854d = aVar3.k(iIntValue);
                return 0;
            case 2:
                is6Var.f401855e = aVar3.k(iIntValue);
                return 0;
            case 3:
                is6Var.f401856f = aVar3.g(iIntValue);
                return 0;
            case 4:
                is6Var.f401857g = aVar3.k(iIntValue);
                return 0;
            case 5:
                is6Var.f401858h = aVar3.k(iIntValue);
                return 0;
            case 6:
                is6Var.f401859i = aVar3.k(iIntValue);
                return 0;
            case 7:
                is6Var.f401860m = aVar3.k(iIntValue);
                return 0;
            case 8:
                is6Var.f401861n = aVar3.k(iIntValue);
                return 0;
            case 9:
                is6Var.f401862o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

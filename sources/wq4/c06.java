package wq4;

/* loaded from: classes7.dex */
public class c06 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396036d;

    /* renamed from: e */
    public String f396037e;

    /* renamed from: f */
    public String f396038f;

    /* renamed from: g */
    public String f396039g;

    /* renamed from: h */
    public int f396040h;

    /* renamed from: i */
    public String f396041i;

    /* renamed from: m */
    public String f396042m;

    /* renamed from: n */
    public String f396043n;

    /* renamed from: o */
    public int f396044o;

    /* renamed from: p */
    public String f396045p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c06)) {
            return false;
        }
        c06 c06Var = (c06) fVar;
        return oy0.f.a(this.f396036d, c06Var.f396036d) && oy0.f.a(this.f396037e, c06Var.f396037e) && oy0.f.a(this.f396038f, c06Var.f396038f) && oy0.f.a(this.f396039g, c06Var.f396039g) && oy0.f.a(Integer.valueOf(this.f396040h), Integer.valueOf(c06Var.f396040h)) && oy0.f.a(this.f396041i, c06Var.f396041i) && oy0.f.a(this.f396042m, c06Var.f396042m) && oy0.f.a(this.f396043n, c06Var.f396043n) && oy0.f.a(Integer.valueOf(this.f396044o), Integer.valueOf(c06Var.f396044o)) && oy0.f.a(this.f396045p, c06Var.f396045p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396036d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396037e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396038f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396039g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f396040h);
            String str5 = this.f396041i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f396042m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f396043n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f396044o);
            String str8 = this.f396045p;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f396036d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f396037e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f396038f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f396039g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            int iE = iJ + gl5.a.e(5, this.f396040h);
            String str13 = this.f396041i;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f396042m;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            String str15 = this.f396043n;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            int iE2 = iE + gl5.a.e(9, this.f396044o);
            String str16 = this.f396045p;
            return str16 != null ? iE2 + gl5.a.j(10, str16) : iE2;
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
        c06 c06Var = (c06) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                c06Var.f396036d = aVar3.k(iIntValue);
                return 0;
            case 2:
                c06Var.f396037e = aVar3.k(iIntValue);
                return 0;
            case 3:
                c06Var.f396038f = aVar3.k(iIntValue);
                return 0;
            case 4:
                c06Var.f396039g = aVar3.k(iIntValue);
                return 0;
            case 5:
                c06Var.f396040h = aVar3.g(iIntValue);
                return 0;
            case 6:
                c06Var.f396041i = aVar3.k(iIntValue);
                return 0;
            case 7:
                c06Var.f396042m = aVar3.k(iIntValue);
                return 0;
            case 8:
                c06Var.f396043n = aVar3.k(iIntValue);
                return 0;
            case 9:
                c06Var.f396044o = aVar3.g(iIntValue);
                return 0;
            case 10:
                c06Var.f396045p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

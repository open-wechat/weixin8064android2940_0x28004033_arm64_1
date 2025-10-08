package wq4;

/* loaded from: classes8.dex */
public class vi5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412557d;

    /* renamed from: e */
    public String f412558e;

    /* renamed from: f */
    public int f412559f;

    /* renamed from: g */
    public String f412560g;

    /* renamed from: h */
    public String f412561h;

    /* renamed from: i */
    public String f412562i;

    /* renamed from: m */
    public String f412563m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vi5)) {
            return false;
        }
        vi5 vi5Var = (vi5) fVar;
        return oy0.f.a(this.f412557d, vi5Var.f412557d) && oy0.f.a(this.f412558e, vi5Var.f412558e) && oy0.f.a(Integer.valueOf(this.f412559f), Integer.valueOf(vi5Var.f412559f)) && oy0.f.a(this.f412560g, vi5Var.f412560g) && oy0.f.a(this.f412561h, vi5Var.f412561h) && oy0.f.a(this.f412562i, vi5Var.f412562i) && oy0.f.a(this.f412563m, vi5Var.f412563m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412557d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412558e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f412559f);
            String str3 = this.f412560g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412561h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412562i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f412563m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f412557d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f412558e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f412559f);
            String str9 = this.f412560g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f412561h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f412562i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f412563m;
            return str12 != null ? iE + gl5.a.j(7, str12) : iE;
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
        vi5 vi5Var = (vi5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vi5Var.f412557d = aVar3.k(iIntValue);
                return 0;
            case 2:
                vi5Var.f412558e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vi5Var.f412559f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vi5Var.f412560g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vi5Var.f412561h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vi5Var.f412562i = aVar3.k(iIntValue);
                return 0;
            case 7:
                vi5Var.f412563m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

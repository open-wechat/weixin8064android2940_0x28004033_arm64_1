package wq4;

/* loaded from: classes2.dex */
public class n54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f405398d;

    /* renamed from: e */
    public String f405399e;

    /* renamed from: f */
    public String f405400f;

    /* renamed from: g */
    public String f405401g;

    /* renamed from: h */
    public String f405402h;

    /* renamed from: i */
    public String f405403i;

    /* renamed from: m */
    public String f405404m;

    /* renamed from: n */
    public boolean f405405n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n54)) {
            return false;
        }
        n54 n54Var = (n54) fVar;
        return oy0.f.a(this.f405398d, n54Var.f405398d) && oy0.f.a(this.f405399e, n54Var.f405399e) && oy0.f.a(this.f405400f, n54Var.f405400f) && oy0.f.a(this.f405401g, n54Var.f405401g) && oy0.f.a(this.f405402h, n54Var.f405402h) && oy0.f.a(this.f405403i, n54Var.f405403i) && oy0.f.a(this.f405404m, n54Var.f405404m) && oy0.f.a(Boolean.valueOf(this.f405405n), Boolean.valueOf(n54Var.f405405n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405398d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405399e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405400f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405401g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405402h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f405403i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f405404m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.a(9, this.f405405n);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f405398d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f405399e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f405400f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f405401g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f405402h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            String str13 = this.f405403i;
            if (str13 != null) {
                iJ += gl5.a.j(7, str13);
            }
            String str14 = this.f405404m;
            if (str14 != null) {
                iJ += gl5.a.j(8, str14);
            }
            return iJ + gl5.a.a(9, this.f405405n);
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
        n54 n54Var = (n54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n54Var.f405398d = aVar3.k(iIntValue);
                return 0;
            case 2:
                n54Var.f405399e = aVar3.k(iIntValue);
                return 0;
            case 3:
                n54Var.f405400f = aVar3.k(iIntValue);
                return 0;
            case 4:
                n54Var.f405401g = aVar3.k(iIntValue);
                return 0;
            case 5:
                n54Var.f405402h = aVar3.k(iIntValue);
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                n54Var.f405403i = aVar3.k(iIntValue);
                return 0;
            case 8:
                n54Var.f405404m = aVar3.k(iIntValue);
                return 0;
            case 9:
                n54Var.f405405n = aVar3.c(iIntValue);
                return 0;
        }
    }
}

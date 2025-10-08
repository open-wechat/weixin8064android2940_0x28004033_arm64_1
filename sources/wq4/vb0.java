package wq4;

/* loaded from: classes9.dex */
public class vb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412383d;

    /* renamed from: e, reason: collision with root package name */
    public String f412384e;

    /* renamed from: f, reason: collision with root package name */
    public String f412385f;

    /* renamed from: g, reason: collision with root package name */
    public String f412386g;

    /* renamed from: h, reason: collision with root package name */
    public String f412387h;

    /* renamed from: i, reason: collision with root package name */
    public String f412388i;

    /* renamed from: m, reason: collision with root package name */
    public String f412389m;

    /* renamed from: n, reason: collision with root package name */
    public String f412390n;

    /* renamed from: o, reason: collision with root package name */
    public String f412391o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vb0)) {
            return false;
        }
        vb0 vb0Var = (vb0) fVar;
        return oy0.f.a(this.f412383d, vb0Var.f412383d) && oy0.f.a(this.f412384e, vb0Var.f412384e) && oy0.f.a(this.f412385f, vb0Var.f412385f) && oy0.f.a(this.f412386g, vb0Var.f412386g) && oy0.f.a(this.f412387h, vb0Var.f412387h) && oy0.f.a(this.f412388i, vb0Var.f412388i) && oy0.f.a(this.f412389m, vb0Var.f412389m) && oy0.f.a(this.f412390n, vb0Var.f412390n) && oy0.f.a(this.f412391o, vb0Var.f412391o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412383d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412384e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f412385f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f412386g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f412387h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f412388i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f412389m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f412390n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            String str9 = this.f412391o;
            if (str9 != null) {
                aVar.j(9, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            String str10 = this.f412383d;
            int iJ = str10 != null ? 0 + gl5.a.j(1, str10) : 0;
            String str11 = this.f412384e;
            if (str11 != null) {
                iJ += gl5.a.j(2, str11);
            }
            String str12 = this.f412385f;
            if (str12 != null) {
                iJ += gl5.a.j(3, str12);
            }
            String str13 = this.f412386g;
            if (str13 != null) {
                iJ += gl5.a.j(4, str13);
            }
            String str14 = this.f412387h;
            if (str14 != null) {
                iJ += gl5.a.j(5, str14);
            }
            String str15 = this.f412388i;
            if (str15 != null) {
                iJ += gl5.a.j(6, str15);
            }
            String str16 = this.f412389m;
            if (str16 != null) {
                iJ += gl5.a.j(7, str16);
            }
            String str17 = this.f412390n;
            if (str17 != null) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f412391o;
            return str18 != null ? iJ + gl5.a.j(9, str18) : iJ;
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
        vb0 vb0Var = (vb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vb0Var.f412383d = aVar3.k(iIntValue);
                return 0;
            case 2:
                vb0Var.f412384e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vb0Var.f412385f = aVar3.k(iIntValue);
                return 0;
            case 4:
                vb0Var.f412386g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vb0Var.f412387h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vb0Var.f412388i = aVar3.k(iIntValue);
                return 0;
            case 7:
                vb0Var.f412389m = aVar3.k(iIntValue);
                return 0;
            case 8:
                vb0Var.f412390n = aVar3.k(iIntValue);
                return 0;
            case 9:
                vb0Var.f412391o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

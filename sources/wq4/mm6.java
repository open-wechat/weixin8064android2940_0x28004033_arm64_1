package wq4;

/* loaded from: classes7.dex */
public class mm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405032d;

    /* renamed from: e, reason: collision with root package name */
    public String f405033e;

    /* renamed from: f, reason: collision with root package name */
    public String f405034f;

    /* renamed from: g, reason: collision with root package name */
    public String f405035g;

    /* renamed from: h, reason: collision with root package name */
    public String f405036h;

    /* renamed from: i, reason: collision with root package name */
    public String f405037i;

    /* renamed from: m, reason: collision with root package name */
    public int f405038m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mm6)) {
            return false;
        }
        mm6 mm6Var = (mm6) fVar;
        return oy0.f.a(this.f405032d, mm6Var.f405032d) && oy0.f.a(this.f405033e, mm6Var.f405033e) && oy0.f.a(this.f405034f, mm6Var.f405034f) && oy0.f.a(this.f405035g, mm6Var.f405035g) && oy0.f.a(this.f405036h, mm6Var.f405036h) && oy0.f.a(this.f405037i, mm6Var.f405037i) && oy0.f.a(Integer.valueOf(this.f405038m), Integer.valueOf(mm6Var.f405038m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405032d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405033e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405034f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f405035g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f405036h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f405037i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(7, this.f405038m);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f405032d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f405033e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f405034f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f405035g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f405036h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f405037i;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            return iJ + gl5.a.e(7, this.f405038m);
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
        mm6 mm6Var = (mm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mm6Var.f405032d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mm6Var.f405033e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mm6Var.f405034f = aVar3.k(iIntValue);
                return 0;
            case 4:
                mm6Var.f405035g = aVar3.k(iIntValue);
                return 0;
            case 5:
                mm6Var.f405036h = aVar3.k(iIntValue);
                return 0;
            case 6:
                mm6Var.f405037i = aVar3.k(iIntValue);
                return 0;
            case 7:
                mm6Var.f405038m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

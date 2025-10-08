package wq4;

/* loaded from: classes7.dex */
public class ax3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395153d;

    /* renamed from: e, reason: collision with root package name */
    public String f395154e;

    /* renamed from: f, reason: collision with root package name */
    public String f395155f;

    /* renamed from: g, reason: collision with root package name */
    public String f395156g;

    /* renamed from: h, reason: collision with root package name */
    public String f395157h;

    /* renamed from: i, reason: collision with root package name */
    public String f395158i;

    /* renamed from: m, reason: collision with root package name */
    public String f395159m;

    /* renamed from: n, reason: collision with root package name */
    public String f395160n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ax3)) {
            return false;
        }
        ax3 ax3Var = (ax3) fVar;
        return oy0.f.a(this.f395153d, ax3Var.f395153d) && oy0.f.a(this.f395154e, ax3Var.f395154e) && oy0.f.a(this.f395155f, ax3Var.f395155f) && oy0.f.a(this.f395156g, ax3Var.f395156g) && oy0.f.a(this.f395157h, ax3Var.f395157h) && oy0.f.a(this.f395158i, ax3Var.f395158i) && oy0.f.a(this.f395159m, ax3Var.f395159m) && oy0.f.a(this.f395160n, ax3Var.f395160n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395153d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395154e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f395155f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f395156g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f395157h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f395158i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f395159m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f395160n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f395153d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f395154e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f395155f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f395156g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f395157h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            String str14 = this.f395158i;
            if (str14 != null) {
                iJ += gl5.a.j(6, str14);
            }
            String str15 = this.f395159m;
            if (str15 != null) {
                iJ += gl5.a.j(7, str15);
            }
            String str16 = this.f395160n;
            return str16 != null ? iJ + gl5.a.j(8, str16) : iJ;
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
        ax3 ax3Var = (ax3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ax3Var.f395153d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ax3Var.f395154e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ax3Var.f395155f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ax3Var.f395156g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ax3Var.f395157h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ax3Var.f395158i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ax3Var.f395159m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ax3Var.f395160n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

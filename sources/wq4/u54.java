package wq4;

/* loaded from: classes12.dex */
public class u54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411343d;

    /* renamed from: e, reason: collision with root package name */
    public int f411344e;

    /* renamed from: f, reason: collision with root package name */
    public String f411345f;

    /* renamed from: g, reason: collision with root package name */
    public String f411346g;

    /* renamed from: h, reason: collision with root package name */
    public String f411347h;

    /* renamed from: i, reason: collision with root package name */
    public int f411348i;

    /* renamed from: m, reason: collision with root package name */
    public String f411349m;

    /* renamed from: n, reason: collision with root package name */
    public String f411350n;

    /* renamed from: o, reason: collision with root package name */
    public String f411351o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u54)) {
            return false;
        }
        u54 u54Var = (u54) fVar;
        return oy0.f.a(this.f411343d, u54Var.f411343d) && oy0.f.a(Integer.valueOf(this.f411344e), Integer.valueOf(u54Var.f411344e)) && oy0.f.a(this.f411345f, u54Var.f411345f) && oy0.f.a(this.f411346g, u54Var.f411346g) && oy0.f.a(this.f411347h, u54Var.f411347h) && oy0.f.a(Integer.valueOf(this.f411348i), Integer.valueOf(u54Var.f411348i)) && oy0.f.a(this.f411349m, u54Var.f411349m) && oy0.f.a(this.f411350n, u54Var.f411350n) && oy0.f.a(this.f411351o, u54Var.f411351o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411343d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f411344e);
            String str2 = this.f411345f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f411346g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f411347h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f411348i);
            String str5 = this.f411349m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f411350n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f411351o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f411343d;
            int iJ = (str8 != null ? 0 + gl5.a.j(1, str8) : 0) + gl5.a.e(2, this.f411344e);
            String str9 = this.f411345f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f411346g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f411347h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iE = iJ + gl5.a.e(6, this.f411348i);
            String str12 = this.f411349m;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            String str13 = this.f411350n;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f411351o;
            return str14 != null ? iE + gl5.a.j(9, str14) : iE;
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
        u54 u54Var = (u54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                u54Var.f411343d = aVar3.k(iIntValue);
                return 0;
            case 2:
                u54Var.f411344e = aVar3.g(iIntValue);
                return 0;
            case 3:
                u54Var.f411345f = aVar3.k(iIntValue);
                return 0;
            case 4:
                u54Var.f411346g = aVar3.k(iIntValue);
                return 0;
            case 5:
                u54Var.f411347h = aVar3.k(iIntValue);
                return 0;
            case 6:
                u54Var.f411348i = aVar3.g(iIntValue);
                return 0;
            case 7:
                u54Var.f411349m = aVar3.k(iIntValue);
                return 0;
            case 8:
                u54Var.f411350n = aVar3.k(iIntValue);
                return 0;
            case 9:
                u54Var.f411351o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

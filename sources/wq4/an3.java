package wq4;

/* loaded from: classes4.dex */
public class an3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394912d;

    /* renamed from: e, reason: collision with root package name */
    public String f394913e;

    /* renamed from: f, reason: collision with root package name */
    public String f394914f;

    /* renamed from: g, reason: collision with root package name */
    public int f394915g;

    /* renamed from: h, reason: collision with root package name */
    public int f394916h;

    /* renamed from: i, reason: collision with root package name */
    public String f394917i;

    /* renamed from: m, reason: collision with root package name */
    public String f394918m;

    /* renamed from: n, reason: collision with root package name */
    public String f394919n;

    /* renamed from: o, reason: collision with root package name */
    public int f394920o;

    /* renamed from: p, reason: collision with root package name */
    public int f394921p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof an3)) {
            return false;
        }
        an3 an3Var = (an3) fVar;
        return oy0.f.a(this.f394912d, an3Var.f394912d) && oy0.f.a(this.f394913e, an3Var.f394913e) && oy0.f.a(this.f394914f, an3Var.f394914f) && oy0.f.a(Integer.valueOf(this.f394915g), Integer.valueOf(an3Var.f394915g)) && oy0.f.a(Integer.valueOf(this.f394916h), Integer.valueOf(an3Var.f394916h)) && oy0.f.a(this.f394917i, an3Var.f394917i) && oy0.f.a(this.f394918m, an3Var.f394918m) && oy0.f.a(this.f394919n, an3Var.f394919n) && oy0.f.a(Integer.valueOf(this.f394920o), Integer.valueOf(an3Var.f394920o)) && oy0.f.a(Integer.valueOf(this.f394921p), Integer.valueOf(an3Var.f394921p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394912d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394913e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394914f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f394915g);
            aVar.e(5, this.f394916h);
            String str4 = this.f394917i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f394918m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f394919n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f394920o);
            aVar.e(10, this.f394921p);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f394912d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f394913e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f394914f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            int iE = iJ + gl5.a.e(4, this.f394915g) + gl5.a.e(5, this.f394916h);
            String str10 = this.f394917i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f394918m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f394919n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            return iE + gl5.a.e(9, this.f394920o) + gl5.a.e(10, this.f394921p);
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
        an3 an3Var = (an3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                an3Var.f394912d = aVar3.k(iIntValue);
                return 0;
            case 2:
                an3Var.f394913e = aVar3.k(iIntValue);
                return 0;
            case 3:
                an3Var.f394914f = aVar3.k(iIntValue);
                return 0;
            case 4:
                an3Var.f394915g = aVar3.g(iIntValue);
                return 0;
            case 5:
                an3Var.f394916h = aVar3.g(iIntValue);
                return 0;
            case 6:
                an3Var.f394917i = aVar3.k(iIntValue);
                return 0;
            case 7:
                an3Var.f394918m = aVar3.k(iIntValue);
                return 0;
            case 8:
                an3Var.f394919n = aVar3.k(iIntValue);
                return 0;
            case 9:
                an3Var.f394920o = aVar3.g(iIntValue);
                return 0;
            case 10:
                an3Var.f394921p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

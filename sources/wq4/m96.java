package wq4;

/* loaded from: classes7.dex */
public class m96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404783d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f404784e;

    /* renamed from: f, reason: collision with root package name */
    public String f404785f;

    /* renamed from: g, reason: collision with root package name */
    public String f404786g;

    /* renamed from: h, reason: collision with root package name */
    public String f404787h;

    /* renamed from: i, reason: collision with root package name */
    public String f404788i;

    /* renamed from: m, reason: collision with root package name */
    public String f404789m;

    /* renamed from: n, reason: collision with root package name */
    public long f404790n;

    /* renamed from: o, reason: collision with root package name */
    public int f404791o;

    /* renamed from: p, reason: collision with root package name */
    public String f404792p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m96)) {
            return false;
        }
        m96 m96Var = (m96) fVar;
        return oy0.f.a(Integer.valueOf(this.f404783d), Integer.valueOf(m96Var.f404783d)) && oy0.f.a(Integer.valueOf(this.f404784e), Integer.valueOf(m96Var.f404784e)) && oy0.f.a(this.f404785f, m96Var.f404785f) && oy0.f.a(this.f404786g, m96Var.f404786g) && oy0.f.a(this.f404787h, m96Var.f404787h) && oy0.f.a(this.f404788i, m96Var.f404788i) && oy0.f.a(this.f404789m, m96Var.f404789m) && oy0.f.a(Long.valueOf(this.f404790n), Long.valueOf(m96Var.f404790n)) && oy0.f.a(Integer.valueOf(this.f404791o), Integer.valueOf(m96Var.f404791o)) && oy0.f.a(this.f404792p, m96Var.f404792p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404783d);
            aVar.e(2, this.f404784e);
            String str = this.f404785f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f404786g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404787h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f404788i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f404789m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.h(8, this.f404790n);
            aVar.e(9, this.f404791o);
            String str6 = this.f404792p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404783d) + 0 + gl5.a.e(2, this.f404784e);
            String str7 = this.f404785f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f404786g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f404787h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f404788i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f404789m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            int iH = iE + gl5.a.h(8, this.f404790n) + gl5.a.e(9, this.f404791o);
            String str12 = this.f404792p;
            return str12 != null ? iH + gl5.a.j(10, str12) : iH;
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
        m96 m96Var = (m96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                m96Var.f404783d = aVar3.g(iIntValue);
                return 0;
            case 2:
                m96Var.f404784e = aVar3.g(iIntValue);
                return 0;
            case 3:
                m96Var.f404785f = aVar3.k(iIntValue);
                return 0;
            case 4:
                m96Var.f404786g = aVar3.k(iIntValue);
                return 0;
            case 5:
                m96Var.f404787h = aVar3.k(iIntValue);
                return 0;
            case 6:
                m96Var.f404788i = aVar3.k(iIntValue);
                return 0;
            case 7:
                m96Var.f404789m = aVar3.k(iIntValue);
                return 0;
            case 8:
                m96Var.f404790n = aVar3.i(iIntValue);
                return 0;
            case 9:
                m96Var.f404791o = aVar3.g(iIntValue);
                return 0;
            case 10:
                m96Var.f404792p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

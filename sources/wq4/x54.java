package wq4;

/* loaded from: classes2.dex */
public class x54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f414021d;

    /* renamed from: e */
    public String f414022e;

    /* renamed from: f */
    public String f414023f;

    /* renamed from: g */
    public String f414024g;

    /* renamed from: h */
    public String f414025h;

    /* renamed from: i */
    public String f414026i;

    /* renamed from: m */
    public int f414027m;

    /* renamed from: n */
    public String f414028n;

    /* renamed from: o */
    public boolean f414029o;

    /* renamed from: p */
    public int f414030p;

    /* renamed from: q */
    public int f414031q;

    /* renamed from: r */
    public int f414032r;

    /* renamed from: s */
    public int f414033s;

    /* renamed from: t */
    public boolean f414034t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x54)) {
            return false;
        }
        x54 x54Var = (x54) fVar;
        return oy0.f.a(this.f414021d, x54Var.f414021d) && oy0.f.a(this.f414022e, x54Var.f414022e) && oy0.f.a(this.f414023f, x54Var.f414023f) && oy0.f.a(this.f414024g, x54Var.f414024g) && oy0.f.a(this.f414025h, x54Var.f414025h) && oy0.f.a(this.f414026i, x54Var.f414026i) && oy0.f.a(Integer.valueOf(this.f414027m), Integer.valueOf(x54Var.f414027m)) && oy0.f.a(this.f414028n, x54Var.f414028n) && oy0.f.a(Boolean.valueOf(this.f414029o), Boolean.valueOf(x54Var.f414029o)) && oy0.f.a(Integer.valueOf(this.f414030p), Integer.valueOf(x54Var.f414030p)) && oy0.f.a(Integer.valueOf(this.f414031q), Integer.valueOf(x54Var.f414031q)) && oy0.f.a(Integer.valueOf(this.f414032r), Integer.valueOf(x54Var.f414032r)) && oy0.f.a(Integer.valueOf(this.f414033s), Integer.valueOf(x54Var.f414033s)) && oy0.f.a(Boolean.valueOf(this.f414034t), Boolean.valueOf(x54Var.f414034t));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414021d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f414022e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f414023f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f414024g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414025h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f414026i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f414027m);
            String str7 = this.f414028n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.a(10, this.f414029o);
            aVar.e(11, this.f414030p);
            aVar.e(12, this.f414031q);
            aVar.e(13, this.f414032r);
            aVar.e(14, this.f414033s);
            aVar.a(15, this.f414034t);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f414021d;
            int iJ = str8 != null ? gl5.a.j(1, str8) + 0 : 0;
            String str9 = this.f414022e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f414023f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f414024g;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f414025h;
            if (str12 != null) {
                iJ += gl5.a.j(6, str12);
            }
            String str13 = this.f414026i;
            if (str13 != null) {
                iJ += gl5.a.j(7, str13);
            }
            int iE = iJ + gl5.a.e(8, this.f414027m);
            String str14 = this.f414028n;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            return iE + gl5.a.a(10, this.f414029o) + gl5.a.e(11, this.f414030p) + gl5.a.e(12, this.f414031q) + gl5.a.e(13, this.f414032r) + gl5.a.e(14, this.f414033s) + gl5.a.a(15, this.f414034t);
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
        x54 x54Var = (x54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x54Var.f414021d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x54Var.f414022e = aVar3.k(iIntValue);
                return 0;
            case 3:
                x54Var.f414023f = aVar3.k(iIntValue);
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                x54Var.f414024g = aVar3.k(iIntValue);
                return 0;
            case 6:
                x54Var.f414025h = aVar3.k(iIntValue);
                return 0;
            case 7:
                x54Var.f414026i = aVar3.k(iIntValue);
                return 0;
            case 8:
                x54Var.f414027m = aVar3.g(iIntValue);
                return 0;
            case 9:
                x54Var.f414028n = aVar3.k(iIntValue);
                return 0;
            case 10:
                x54Var.f414029o = aVar3.c(iIntValue);
                return 0;
            case 11:
                x54Var.f414030p = aVar3.g(iIntValue);
                return 0;
            case 12:
                x54Var.f414031q = aVar3.g(iIntValue);
                return 0;
            case 13:
                x54Var.f414032r = aVar3.g(iIntValue);
                return 0;
            case 14:
                x54Var.f414033s = aVar3.g(iIntValue);
                return 0;
            case 15:
                x54Var.f414034t = aVar3.c(iIntValue);
                return 0;
        }
    }
}

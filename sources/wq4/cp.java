package wq4;

/* loaded from: classes7.dex */
public class cp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396619d;

    /* renamed from: e, reason: collision with root package name */
    public String f396620e;

    /* renamed from: f, reason: collision with root package name */
    public int f396621f;

    /* renamed from: g, reason: collision with root package name */
    public int f396622g;

    /* renamed from: h, reason: collision with root package name */
    public int f396623h;

    /* renamed from: i, reason: collision with root package name */
    public String f396624i;

    /* renamed from: m, reason: collision with root package name */
    public String f396625m;

    /* renamed from: n, reason: collision with root package name */
    public int f396626n;

    /* renamed from: o, reason: collision with root package name */
    public int f396627o;

    /* renamed from: p, reason: collision with root package name */
    public int f396628p;

    /* renamed from: q, reason: collision with root package name */
    public String f396629q;

    /* renamed from: r, reason: collision with root package name */
    public String f396630r;

    /* renamed from: s, reason: collision with root package name */
    public String f396631s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cp)) {
            return false;
        }
        cp cpVar = (cp) fVar;
        return oy0.f.a(this.f396619d, cpVar.f396619d) && oy0.f.a(this.f396620e, cpVar.f396620e) && oy0.f.a(Integer.valueOf(this.f396621f), Integer.valueOf(cpVar.f396621f)) && oy0.f.a(Integer.valueOf(this.f396622g), Integer.valueOf(cpVar.f396622g)) && oy0.f.a(Integer.valueOf(this.f396623h), Integer.valueOf(cpVar.f396623h)) && oy0.f.a(this.f396624i, cpVar.f396624i) && oy0.f.a(this.f396625m, cpVar.f396625m) && oy0.f.a(Integer.valueOf(this.f396626n), Integer.valueOf(cpVar.f396626n)) && oy0.f.a(Integer.valueOf(this.f396627o), Integer.valueOf(cpVar.f396627o)) && oy0.f.a(Integer.valueOf(this.f396628p), Integer.valueOf(cpVar.f396628p)) && oy0.f.a(this.f396629q, cpVar.f396629q) && oy0.f.a(this.f396630r, cpVar.f396630r) && oy0.f.a(this.f396631s, cpVar.f396631s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396619d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396620e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f396621f);
            aVar.e(4, this.f396622g);
            aVar.e(5, this.f396623h);
            String str3 = this.f396624i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f396625m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f396626n);
            aVar.e(9, this.f396627o);
            aVar.e(10, this.f396628p);
            String str5 = this.f396629q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f396630r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f396631s;
            if (str7 == null) {
                return 0;
            }
            aVar.j(13, str7);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f396619d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f396620e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f396621f) + gl5.a.e(4, this.f396622g) + gl5.a.e(5, this.f396623h);
            String str10 = this.f396624i;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f396625m;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            int iE2 = iE + gl5.a.e(8, this.f396626n) + gl5.a.e(9, this.f396627o) + gl5.a.e(10, this.f396628p);
            String str12 = this.f396629q;
            if (str12 != null) {
                iE2 += gl5.a.j(11, str12);
            }
            String str13 = this.f396630r;
            if (str13 != null) {
                iE2 += gl5.a.j(12, str13);
            }
            String str14 = this.f396631s;
            return str14 != null ? iE2 + gl5.a.j(13, str14) : iE2;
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
        cp cpVar = (cp) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cpVar.f396619d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cpVar.f396620e = aVar3.k(iIntValue);
                return 0;
            case 3:
                cpVar.f396621f = aVar3.g(iIntValue);
                return 0;
            case 4:
                cpVar.f396622g = aVar3.g(iIntValue);
                return 0;
            case 5:
                cpVar.f396623h = aVar3.g(iIntValue);
                return 0;
            case 6:
                cpVar.f396624i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cpVar.f396625m = aVar3.k(iIntValue);
                return 0;
            case 8:
                cpVar.f396626n = aVar3.g(iIntValue);
                return 0;
            case 9:
                cpVar.f396627o = aVar3.g(iIntValue);
                return 0;
            case 10:
                cpVar.f396628p = aVar3.g(iIntValue);
                return 0;
            case 11:
                cpVar.f396629q = aVar3.k(iIntValue);
                return 0;
            case 12:
                cpVar.f396630r = aVar3.k(iIntValue);
                return 0;
            case 13:
                cpVar.f396631s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

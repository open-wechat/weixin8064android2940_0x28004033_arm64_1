package wq4;

/* loaded from: classes3.dex */
public class gd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399814d;

    /* renamed from: e, reason: collision with root package name */
    public String f399815e;

    /* renamed from: f, reason: collision with root package name */
    public String f399816f;

    /* renamed from: g, reason: collision with root package name */
    public String f399817g;

    /* renamed from: h, reason: collision with root package name */
    public String f399818h;

    /* renamed from: i, reason: collision with root package name */
    public int f399819i;

    /* renamed from: m, reason: collision with root package name */
    public int f399820m;

    /* renamed from: n, reason: collision with root package name */
    public int f399821n;

    /* renamed from: o, reason: collision with root package name */
    public String f399822o;

    /* renamed from: p, reason: collision with root package name */
    public String f399823p;

    /* renamed from: q, reason: collision with root package name */
    public String f399824q;

    /* renamed from: r, reason: collision with root package name */
    public String f399825r;

    /* renamed from: s, reason: collision with root package name */
    public String f399826s;

    /* renamed from: t, reason: collision with root package name */
    public String f399827t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) fVar;
        return oy0.f.a(this.f399814d, gdVar.f399814d) && oy0.f.a(this.f399815e, gdVar.f399815e) && oy0.f.a(this.f399816f, gdVar.f399816f) && oy0.f.a(this.f399817g, gdVar.f399817g) && oy0.f.a(this.f399818h, gdVar.f399818h) && oy0.f.a(Integer.valueOf(this.f399819i), Integer.valueOf(gdVar.f399819i)) && oy0.f.a(Integer.valueOf(this.f399820m), Integer.valueOf(gdVar.f399820m)) && oy0.f.a(Integer.valueOf(this.f399821n), Integer.valueOf(gdVar.f399821n)) && oy0.f.a(this.f399822o, gdVar.f399822o) && oy0.f.a(this.f399823p, gdVar.f399823p) && oy0.f.a(this.f399824q, gdVar.f399824q) && oy0.f.a(this.f399825r, gdVar.f399825r) && oy0.f.a(this.f399826s, gdVar.f399826s) && oy0.f.a(this.f399827t, gdVar.f399827t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399814d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399815e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399816f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f399817g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f399818h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f399819i);
            aVar.e(7, this.f399820m);
            aVar.e(8, this.f399821n);
            String str6 = this.f399822o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f399823p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f399824q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f399825r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f399826s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f399827t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f399814d;
            int iJ = str12 != null ? gl5.a.j(1, str12) + 0 : 0;
            String str13 = this.f399815e;
            if (str13 != null) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f399816f;
            if (str14 != null) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f399817g;
            if (str15 != null) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f399818h;
            if (str16 != null) {
                iJ += gl5.a.j(5, str16);
            }
            int iE = iJ + gl5.a.e(6, this.f399819i) + gl5.a.e(7, this.f399820m) + gl5.a.e(8, this.f399821n);
            String str17 = this.f399822o;
            if (str17 != null) {
                iE += gl5.a.j(9, str17);
            }
            String str18 = this.f399823p;
            if (str18 != null) {
                iE += gl5.a.j(10, str18);
            }
            String str19 = this.f399824q;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            String str20 = this.f399825r;
            if (str20 != null) {
                iE += gl5.a.j(12, str20);
            }
            String str21 = this.f399826s;
            if (str21 != null) {
                iE += gl5.a.j(13, str21);
            }
            String str22 = this.f399827t;
            return str22 != null ? iE + gl5.a.j(14, str22) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        gd gdVar = (gd) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gdVar.f399814d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gdVar.f399815e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gdVar.f399816f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gdVar.f399817g = aVar3.k(iIntValue);
                return 0;
            case 5:
                gdVar.f399818h = aVar3.k(iIntValue);
                return 0;
            case 6:
                gdVar.f399819i = aVar3.g(iIntValue);
                return 0;
            case 7:
                gdVar.f399820m = aVar3.g(iIntValue);
                return 0;
            case 8:
                gdVar.f399821n = aVar3.g(iIntValue);
                return 0;
            case 9:
                gdVar.f399822o = aVar3.k(iIntValue);
                return 0;
            case 10:
                gdVar.f399823p = aVar3.k(iIntValue);
                return 0;
            case 11:
                gdVar.f399824q = aVar3.k(iIntValue);
                return 0;
            case 12:
                gdVar.f399825r = aVar3.k(iIntValue);
                return 0;
            case 13:
                gdVar.f399826s = aVar3.k(iIntValue);
                return 0;
            case 14:
                gdVar.f399827t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

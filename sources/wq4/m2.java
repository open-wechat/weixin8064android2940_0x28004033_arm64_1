package wq4;

/* loaded from: classes4.dex */
public class m2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404598d;

    /* renamed from: e, reason: collision with root package name */
    public int f404599e;

    /* renamed from: f, reason: collision with root package name */
    public int f404600f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404601g;

    /* renamed from: h, reason: collision with root package name */
    public int f404602h;

    /* renamed from: i, reason: collision with root package name */
    public int f404603i;

    /* renamed from: m, reason: collision with root package name */
    public String f404604m;

    /* renamed from: n, reason: collision with root package name */
    public String f404605n;

    /* renamed from: o, reason: collision with root package name */
    public String f404606o;

    /* renamed from: p, reason: collision with root package name */
    public String f404607p;

    /* renamed from: q, reason: collision with root package name */
    public String f404608q;

    /* renamed from: r, reason: collision with root package name */
    public String f404609r;

    /* renamed from: s, reason: collision with root package name */
    public String f404610s;

    /* renamed from: t, reason: collision with root package name */
    public String f404611t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) fVar;
        return oy0.f.a(Integer.valueOf(this.f404598d), Integer.valueOf(m2Var.f404598d)) && oy0.f.a(Integer.valueOf(this.f404599e), Integer.valueOf(m2Var.f404599e)) && oy0.f.a(Integer.valueOf(this.f404600f), Integer.valueOf(m2Var.f404600f)) && oy0.f.a(this.f404601g, m2Var.f404601g) && oy0.f.a(Integer.valueOf(this.f404602h), Integer.valueOf(m2Var.f404602h)) && oy0.f.a(Integer.valueOf(this.f404603i), Integer.valueOf(m2Var.f404603i)) && oy0.f.a(this.f404604m, m2Var.f404604m) && oy0.f.a(this.f404605n, m2Var.f404605n) && oy0.f.a(this.f404606o, m2Var.f404606o) && oy0.f.a(this.f404607p, m2Var.f404607p) && oy0.f.a(this.f404608q, m2Var.f404608q) && oy0.f.a(this.f404609r, m2Var.f404609r) && oy0.f.a(this.f404610s, m2Var.f404610s) && oy0.f.a(this.f404611t, m2Var.f404611t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404598d);
            aVar.e(2, this.f404599e);
            aVar.e(3, this.f404600f);
            com.tencent.mm.protobuf.g gVar = this.f404601g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f404602h);
            aVar.e(6, this.f404603i);
            String str = this.f404604m;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f404605n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f404606o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f404607p;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f404608q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f404609r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f404610s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f404611t;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404598d) + 0 + gl5.a.e(2, this.f404599e) + gl5.a.e(3, this.f404600f);
            com.tencent.mm.protobuf.g gVar2 = this.f404601g;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            int iE2 = iE + gl5.a.e(5, this.f404602h) + gl5.a.e(6, this.f404603i);
            String str9 = this.f404604m;
            if (str9 != null) {
                iE2 += gl5.a.j(7, str9);
            }
            String str10 = this.f404605n;
            if (str10 != null) {
                iE2 += gl5.a.j(8, str10);
            }
            String str11 = this.f404606o;
            if (str11 != null) {
                iE2 += gl5.a.j(9, str11);
            }
            String str12 = this.f404607p;
            if (str12 != null) {
                iE2 += gl5.a.j(10, str12);
            }
            String str13 = this.f404608q;
            if (str13 != null) {
                iE2 += gl5.a.j(11, str13);
            }
            String str14 = this.f404609r;
            if (str14 != null) {
                iE2 += gl5.a.j(12, str14);
            }
            String str15 = this.f404610s;
            if (str15 != null) {
                iE2 += gl5.a.j(13, str15);
            }
            String str16 = this.f404611t;
            return str16 != null ? iE2 + gl5.a.j(14, str16) : iE2;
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
        m2 m2Var = (m2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                m2Var.f404598d = aVar3.g(iIntValue);
                return 0;
            case 2:
                m2Var.f404599e = aVar3.g(iIntValue);
                return 0;
            case 3:
                m2Var.f404600f = aVar3.g(iIntValue);
                return 0;
            case 4:
                m2Var.f404601g = aVar3.d(iIntValue);
                return 0;
            case 5:
                m2Var.f404602h = aVar3.g(iIntValue);
                return 0;
            case 6:
                m2Var.f404603i = aVar3.g(iIntValue);
                return 0;
            case 7:
                m2Var.f404604m = aVar3.k(iIntValue);
                return 0;
            case 8:
                m2Var.f404605n = aVar3.k(iIntValue);
                return 0;
            case 9:
                m2Var.f404606o = aVar3.k(iIntValue);
                return 0;
            case 10:
                m2Var.f404607p = aVar3.k(iIntValue);
                return 0;
            case 11:
                m2Var.f404608q = aVar3.k(iIntValue);
                return 0;
            case 12:
                m2Var.f404609r = aVar3.k(iIntValue);
                return 0;
            case 13:
                m2Var.f404610s = aVar3.k(iIntValue);
                return 0;
            case 14:
                m2Var.f404611t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

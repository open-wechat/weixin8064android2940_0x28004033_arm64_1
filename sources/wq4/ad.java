package wq4;

/* loaded from: classes9.dex */
public class ad extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f394651d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f394652e;

    /* renamed from: f */
    public boolean f394653f;

    /* renamed from: g */
    public boolean f394654g;

    /* renamed from: h */
    public String f394655h;

    /* renamed from: i */
    public String f394656i;

    /* renamed from: m */
    public String f394657m;

    /* renamed from: n */
    public String f394658n;

    /* renamed from: o */
    public String f394659o;

    /* renamed from: p */
    public int f394660p;

    /* renamed from: q */
    public int f394661q;

    /* renamed from: q2 */
    public String f394662q2;

    /* renamed from: r */
    public String f394663r;

    /* renamed from: s */
    public String f394664s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ad)) {
            return false;
        }
        ad adVar = (ad) fVar;
        return oy0.f.a(Integer.valueOf(this.f394651d), Integer.valueOf(adVar.f394651d)) && oy0.f.a(this.f394652e, adVar.f394652e) && oy0.f.a(Boolean.valueOf(this.f394653f), Boolean.valueOf(adVar.f394653f)) && oy0.f.a(Boolean.valueOf(this.f394654g), Boolean.valueOf(adVar.f394654g)) && oy0.f.a(this.f394655h, adVar.f394655h) && oy0.f.a(this.f394656i, adVar.f394656i) && oy0.f.a(this.f394657m, adVar.f394657m) && oy0.f.a(this.f394658n, adVar.f394658n) && oy0.f.a(this.f394659o, adVar.f394659o) && oy0.f.a(Integer.valueOf(this.f394660p), Integer.valueOf(adVar.f394660p)) && oy0.f.a(Integer.valueOf(this.f394661q), Integer.valueOf(adVar.f394661q)) && oy0.f.a(this.f394663r, adVar.f394663r) && oy0.f.a(this.f394664s, adVar.f394664s) && oy0.f.a(this.f394662q2, adVar.f394662q2);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394651d);
            com.tencent.mm.protobuf.g gVar = this.f394652e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.a(3, this.f394653f);
            aVar.a(4, this.f394654g);
            String str = this.f394655h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f394656i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f394657m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f394658n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f394659o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f394660p);
            aVar.e(11, this.f394661q);
            String str6 = this.f394663r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f394664s;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            String str8 = this.f394662q2;
            if (str8 != null) {
                aVar.j(14, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394651d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f394652e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            int iA = iE + gl5.a.a(3, this.f394653f) + gl5.a.a(4, this.f394654g);
            String str9 = this.f394655h;
            if (str9 != null) {
                iA += gl5.a.j(5, str9);
            }
            String str10 = this.f394656i;
            if (str10 != null) {
                iA += gl5.a.j(6, str10);
            }
            String str11 = this.f394657m;
            if (str11 != null) {
                iA += gl5.a.j(7, str11);
            }
            String str12 = this.f394658n;
            if (str12 != null) {
                iA += gl5.a.j(8, str12);
            }
            String str13 = this.f394659o;
            if (str13 != null) {
                iA += gl5.a.j(9, str13);
            }
            int iE2 = iA + gl5.a.e(10, this.f394660p) + gl5.a.e(11, this.f394661q);
            String str14 = this.f394663r;
            if (str14 != null) {
                iE2 += gl5.a.j(12, str14);
            }
            String str15 = this.f394664s;
            if (str15 != null) {
                iE2 += gl5.a.j(13, str15);
            }
            String str16 = this.f394662q2;
            return str16 != null ? iE2 + gl5.a.j(14, str16) : iE2;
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
        ad adVar = (ad) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                adVar.f394651d = aVar3.g(iIntValue);
                return 0;
            case 2:
                adVar.f394652e = aVar3.d(iIntValue);
                return 0;
            case 3:
                adVar.f394653f = aVar3.c(iIntValue);
                return 0;
            case 4:
                adVar.f394654g = aVar3.c(iIntValue);
                return 0;
            case 5:
                adVar.f394655h = aVar3.k(iIntValue);
                return 0;
            case 6:
                adVar.f394656i = aVar3.k(iIntValue);
                return 0;
            case 7:
                adVar.f394657m = aVar3.k(iIntValue);
                return 0;
            case 8:
                adVar.f394658n = aVar3.k(iIntValue);
                return 0;
            case 9:
                adVar.f394659o = aVar3.k(iIntValue);
                return 0;
            case 10:
                adVar.f394660p = aVar3.g(iIntValue);
                return 0;
            case 11:
                adVar.f394661q = aVar3.g(iIntValue);
                return 0;
            case 12:
                adVar.f394663r = aVar3.k(iIntValue);
                return 0;
            case 13:
                adVar.f394664s = aVar3.k(iIntValue);
                return 0;
            case 14:
                adVar.f394662q2 = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

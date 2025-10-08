package wq4;

/* loaded from: classes4.dex */
public class vr extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412745d;

    /* renamed from: e */
    public String f412746e;

    /* renamed from: f */
    public String f412747f;

    /* renamed from: g */
    public String f412748g;

    /* renamed from: h */
    public String f412749h;

    /* renamed from: i */
    public String f412750i;

    /* renamed from: m */
    public String f412751m;

    /* renamed from: n */
    public float f412752n;

    /* renamed from: o */
    public float f412753o;

    /* renamed from: p */
    public float f412754p;

    /* renamed from: q */
    public String f412755q;

    /* renamed from: r */
    public String f412756r;

    /* renamed from: s */
    public String f412757s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vr)) {
            return false;
        }
        vr vrVar = (vr) fVar;
        return oy0.f.a(this.f412745d, vrVar.f412745d) && oy0.f.a(this.f412746e, vrVar.f412746e) && oy0.f.a(this.f412747f, vrVar.f412747f) && oy0.f.a(this.f412748g, vrVar.f412748g) && oy0.f.a(this.f412749h, vrVar.f412749h) && oy0.f.a(this.f412750i, vrVar.f412750i) && oy0.f.a(this.f412751m, vrVar.f412751m) && oy0.f.a(Float.valueOf(this.f412752n), Float.valueOf(vrVar.f412752n)) && oy0.f.a(Float.valueOf(this.f412753o), Float.valueOf(vrVar.f412753o)) && oy0.f.a(Float.valueOf(this.f412754p), Float.valueOf(vrVar.f412754p)) && oy0.f.a(this.f412755q, vrVar.f412755q) && oy0.f.a(this.f412756r, vrVar.f412756r) && oy0.f.a(this.f412757s, vrVar.f412757s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412745d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412746e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f412747f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f412748g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f412749h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f412750i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f412751m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.d(8, this.f412752n);
            aVar.d(9, this.f412753o);
            aVar.d(10, this.f412754p);
            String str8 = this.f412755q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f412756r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f412757s;
            if (str10 == null) {
                return 0;
            }
            aVar.j(13, str10);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f412745d;
            int iJ = str11 != null ? 0 + gl5.a.j(1, str11) : 0;
            String str12 = this.f412746e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f412747f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f412748g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f412749h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f412750i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            String str17 = this.f412751m;
            if (str17 != null) {
                iJ += gl5.a.j(7, str17);
            }
            int iD = iJ + gl5.a.d(8, this.f412752n) + gl5.a.d(9, this.f412753o) + gl5.a.d(10, this.f412754p);
            String str18 = this.f412755q;
            if (str18 != null) {
                iD += gl5.a.j(11, str18);
            }
            String str19 = this.f412756r;
            if (str19 != null) {
                iD += gl5.a.j(12, str19);
            }
            String str20 = this.f412757s;
            return str20 != null ? iD + gl5.a.j(13, str20) : iD;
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
        vr vrVar = (vr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vrVar.f412745d = aVar3.k(iIntValue);
                return 0;
            case 2:
                vrVar.f412746e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vrVar.f412747f = aVar3.k(iIntValue);
                return 0;
            case 4:
                vrVar.f412748g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vrVar.f412749h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vrVar.f412750i = aVar3.k(iIntValue);
                return 0;
            case 7:
                vrVar.f412751m = aVar3.k(iIntValue);
                return 0;
            case 8:
                vrVar.f412752n = aVar3.f(iIntValue);
                return 0;
            case 9:
                vrVar.f412753o = aVar3.f(iIntValue);
                return 0;
            case 10:
                vrVar.f412754p = aVar3.f(iIntValue);
                return 0;
            case 11:
                vrVar.f412755q = aVar3.k(iIntValue);
                return 0;
            case 12:
                vrVar.f412756r = aVar3.k(iIntValue);
                return 0;
            case 13:
                vrVar.f412757s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

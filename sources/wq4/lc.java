package wq4;

/* loaded from: classes10.dex */
public class lc extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403938d;

    /* renamed from: e */
    public String f403939e;

    /* renamed from: f */
    public String f403940f;

    /* renamed from: g */
    public String f403941g;

    /* renamed from: h */
    public String f403942h;

    /* renamed from: i */
    public String f403943i;

    /* renamed from: m */
    public String f403944m;

    /* renamed from: n */
    public String f403945n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lc)) {
            return false;
        }
        lc lcVar = (lc) fVar;
        return oy0.f.a(this.f403938d, lcVar.f403938d) && oy0.f.a(this.f403939e, lcVar.f403939e) && oy0.f.a(this.f403940f, lcVar.f403940f) && oy0.f.a(this.f403941g, lcVar.f403941g) && oy0.f.a(this.f403942h, lcVar.f403942h) && oy0.f.a(this.f403943i, lcVar.f403943i) && oy0.f.a(this.f403944m, lcVar.f403944m) && oy0.f.a(this.f403945n, lcVar.f403945n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403938d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403939e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403940f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f403941g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f403942h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f403943i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f403944m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            String str8 = this.f403945n;
            if (str8 != null) {
                aVar.j(8, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f403938d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f403939e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f403940f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f403941g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f403942h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            String str14 = this.f403943i;
            if (str14 != null) {
                iJ += gl5.a.j(6, str14);
            }
            String str15 = this.f403944m;
            if (str15 != null) {
                iJ += gl5.a.j(7, str15);
            }
            String str16 = this.f403945n;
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
        lc lcVar = (lc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lcVar.f403938d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lcVar.f403939e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lcVar.f403940f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lcVar.f403941g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lcVar.f403942h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lcVar.f403943i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lcVar.f403944m = aVar3.k(iIntValue);
                return 0;
            case 8:
                lcVar.f403945n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

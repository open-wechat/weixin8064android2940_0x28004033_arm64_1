package wq4;

/* loaded from: classes13.dex */
public class ts extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410998d;

    /* renamed from: e, reason: collision with root package name */
    public String f410999e;

    /* renamed from: f, reason: collision with root package name */
    public String f411000f;

    /* renamed from: g, reason: collision with root package name */
    public String f411001g;

    /* renamed from: h, reason: collision with root package name */
    public long f411002h;

    /* renamed from: i, reason: collision with root package name */
    public String f411003i;

    /* renamed from: m, reason: collision with root package name */
    public String f411004m;

    /* renamed from: n, reason: collision with root package name */
    public String f411005n;

    /* renamed from: o, reason: collision with root package name */
    public String f411006o;

    /* renamed from: p, reason: collision with root package name */
    public String f411007p;

    /* renamed from: q, reason: collision with root package name */
    public String f411008q;

    /* renamed from: r, reason: collision with root package name */
    public String f411009r;

    /* renamed from: s, reason: collision with root package name */
    public String f411010s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ts)) {
            return false;
        }
        ts tsVar = (ts) fVar;
        return oy0.f.a(this.f410998d, tsVar.f410998d) && oy0.f.a(this.f410999e, tsVar.f410999e) && oy0.f.a(this.f411000f, tsVar.f411000f) && oy0.f.a(this.f411001g, tsVar.f411001g) && oy0.f.a(Long.valueOf(this.f411002h), Long.valueOf(tsVar.f411002h)) && oy0.f.a(this.f411003i, tsVar.f411003i) && oy0.f.a(this.f411004m, tsVar.f411004m) && oy0.f.a(this.f411005n, tsVar.f411005n) && oy0.f.a(this.f411006o, tsVar.f411006o) && oy0.f.a(this.f411007p, tsVar.f411007p) && oy0.f.a(this.f411008q, tsVar.f411008q) && oy0.f.a(this.f411009r, tsVar.f411009r) && oy0.f.a(this.f411010s, tsVar.f411010s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410998d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410999e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f411000f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f411001g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.h(5, this.f411002h);
            String str5 = this.f411003i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f411004m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f411005n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f411006o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            String str9 = this.f411007p;
            if (str9 != null) {
                aVar.j(10, str9);
            }
            String str10 = this.f411008q;
            if (str10 != null) {
                aVar.j(11, str10);
            }
            String str11 = this.f411009r;
            if (str11 != null) {
                aVar.j(12, str11);
            }
            String str12 = this.f411010s;
            if (str12 == null) {
                return 0;
            }
            aVar.j(13, str12);
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f410998d;
            int iJ = str13 != null ? 0 + gl5.a.j(1, str13) : 0;
            String str14 = this.f410999e;
            if (str14 != null) {
                iJ += gl5.a.j(2, str14);
            }
            String str15 = this.f411000f;
            if (str15 != null) {
                iJ += gl5.a.j(3, str15);
            }
            String str16 = this.f411001g;
            if (str16 != null) {
                iJ += gl5.a.j(4, str16);
            }
            int iH = iJ + gl5.a.h(5, this.f411002h);
            String str17 = this.f411003i;
            if (str17 != null) {
                iH += gl5.a.j(6, str17);
            }
            String str18 = this.f411004m;
            if (str18 != null) {
                iH += gl5.a.j(7, str18);
            }
            String str19 = this.f411005n;
            if (str19 != null) {
                iH += gl5.a.j(8, str19);
            }
            String str20 = this.f411006o;
            if (str20 != null) {
                iH += gl5.a.j(9, str20);
            }
            String str21 = this.f411007p;
            if (str21 != null) {
                iH += gl5.a.j(10, str21);
            }
            String str22 = this.f411008q;
            if (str22 != null) {
                iH += gl5.a.j(11, str22);
            }
            String str23 = this.f411009r;
            if (str23 != null) {
                iH += gl5.a.j(12, str23);
            }
            String str24 = this.f411010s;
            return str24 != null ? iH + gl5.a.j(13, str24) : iH;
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
        ts tsVar = (ts) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tsVar.f410998d = aVar3.k(iIntValue);
                return 0;
            case 2:
                tsVar.f410999e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tsVar.f411000f = aVar3.k(iIntValue);
                return 0;
            case 4:
                tsVar.f411001g = aVar3.k(iIntValue);
                return 0;
            case 5:
                tsVar.f411002h = aVar3.i(iIntValue);
                return 0;
            case 6:
                tsVar.f411003i = aVar3.k(iIntValue);
                return 0;
            case 7:
                tsVar.f411004m = aVar3.k(iIntValue);
                return 0;
            case 8:
                tsVar.f411005n = aVar3.k(iIntValue);
                return 0;
            case 9:
                tsVar.f411006o = aVar3.k(iIntValue);
                return 0;
            case 10:
                tsVar.f411007p = aVar3.k(iIntValue);
                return 0;
            case 11:
                tsVar.f411008q = aVar3.k(iIntValue);
                return 0;
            case 12:
                tsVar.f411009r = aVar3.k(iIntValue);
                return 0;
            case 13:
                tsVar.f411010s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}

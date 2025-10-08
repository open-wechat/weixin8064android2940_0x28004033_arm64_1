package gf5;

/* loaded from: classes2.dex */
public class fa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239908d;

    /* renamed from: e, reason: collision with root package name */
    public String f239909e;

    /* renamed from: f, reason: collision with root package name */
    public String f239910f;

    /* renamed from: g, reason: collision with root package name */
    public String f239911g;

    /* renamed from: h, reason: collision with root package name */
    public String f239912h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f239913i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f239914m;

    /* renamed from: n, reason: collision with root package name */
    public String f239915n;

    /* renamed from: o, reason: collision with root package name */
    public String f239916o;

    /* renamed from: p, reason: collision with root package name */
    public String f239917p;

    /* renamed from: q, reason: collision with root package name */
    public String f239918q;

    /* renamed from: r, reason: collision with root package name */
    public String f239919r;

    /* renamed from: s, reason: collision with root package name */
    public String f239920s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f239921t = new boolean[14];

    static {
        new fa();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fa parseFrom(byte[] bArr) {
        return (fa) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fa)) {
            return false;
        }
        fa faVar = (fa) fVar;
        return oy0.f.a(this.f239908d, faVar.f239908d) && oy0.f.a(this.f239909e, faVar.f239909e) && oy0.f.a(this.f239910f, faVar.f239910f) && oy0.f.a(this.f239911g, faVar.f239911g) && oy0.f.a(this.f239912h, faVar.f239912h) && oy0.f.a(Boolean.valueOf(this.f239913i), Boolean.valueOf(faVar.f239913i)) && oy0.f.a(Boolean.valueOf(this.f239914m), Boolean.valueOf(faVar.f239914m)) && oy0.f.a(this.f239915n, faVar.f239915n) && oy0.f.a(this.f239916o, faVar.f239916o) && oy0.f.a(this.f239917p, faVar.f239917p) && oy0.f.a(this.f239918q, faVar.f239918q) && oy0.f.a(this.f239919r, faVar.f239919r) && oy0.f.a(this.f239920s, faVar.f239920s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fa();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239921t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239908d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239909e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239910f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239911g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239912h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.a(6, this.f239913i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f239914m);
            }
            String str6 = this.f239915n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            String str7 = this.f239916o;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            String str8 = this.f239917p;
            if (str8 != null && zArr[10]) {
                aVar.j(10, str8);
            }
            String str9 = this.f239918q;
            if (str9 != null && zArr[11]) {
                aVar.j(11, str9);
            }
            String str10 = this.f239919r;
            if (str10 != null && zArr[12]) {
                aVar.j(12, str10);
            }
            String str11 = this.f239920s;
            if (str11 == null || !zArr[13]) {
                return 0;
            }
            aVar.j(13, str11);
            return 0;
        }
        if (i16 == 1) {
            String str12 = this.f239908d;
            int iJ = (str12 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str12);
            String str13 = this.f239909e;
            if (str13 != null && zArr[2]) {
                iJ += gl5.a.j(2, str13);
            }
            String str14 = this.f239910f;
            if (str14 != null && zArr[3]) {
                iJ += gl5.a.j(3, str14);
            }
            String str15 = this.f239911g;
            if (str15 != null && zArr[4]) {
                iJ += gl5.a.j(4, str15);
            }
            String str16 = this.f239912h;
            if (str16 != null && zArr[5]) {
                iJ += gl5.a.j(5, str16);
            }
            if (zArr[6]) {
                iJ += gl5.a.a(6, this.f239913i);
            }
            if (zArr[7]) {
                iJ += gl5.a.a(7, this.f239914m);
            }
            String str17 = this.f239915n;
            if (str17 != null && zArr[8]) {
                iJ += gl5.a.j(8, str17);
            }
            String str18 = this.f239916o;
            if (str18 != null && zArr[9]) {
                iJ += gl5.a.j(9, str18);
            }
            String str19 = this.f239917p;
            if (str19 != null && zArr[10]) {
                iJ += gl5.a.j(10, str19);
            }
            String str20 = this.f239918q;
            if (str20 != null && zArr[11]) {
                iJ += gl5.a.j(11, str20);
            }
            String str21 = this.f239919r;
            if (str21 != null && zArr[12]) {
                iJ += gl5.a.j(12, str21);
            }
            String str22 = this.f239920s;
            return (str22 == null || !zArr[13]) ? iJ : iJ + gl5.a.j(13, str22);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f239908d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239909e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239910f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239911g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239912h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239913i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239914m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239915n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239916o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239917p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f239918q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f239919r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f239920s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}

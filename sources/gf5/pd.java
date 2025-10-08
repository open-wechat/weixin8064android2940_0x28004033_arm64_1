package gf5;

/* loaded from: classes2.dex */
public class pd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243345d;

    /* renamed from: e, reason: collision with root package name */
    public int f243346e;

    /* renamed from: f, reason: collision with root package name */
    public String f243347f;

    /* renamed from: g, reason: collision with root package name */
    public long f243348g;

    /* renamed from: h, reason: collision with root package name */
    public String f243349h;

    /* renamed from: i, reason: collision with root package name */
    public String f243350i;

    /* renamed from: m, reason: collision with root package name */
    public String f243351m;

    /* renamed from: n, reason: collision with root package name */
    public int f243352n;

    /* renamed from: o, reason: collision with root package name */
    public String f243353o;

    /* renamed from: p, reason: collision with root package name */
    public String f243354p;

    /* renamed from: q, reason: collision with root package name */
    public String f243355q;

    /* renamed from: r, reason: collision with root package name */
    public String f243356r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f243357s = new boolean[13];

    static {
        new pd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pd parseFrom(byte[] bArr) {
        return (pd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pd)) {
            return false;
        }
        pd pdVar = (pd) fVar;
        return oy0.f.a(Integer.valueOf(this.f243345d), Integer.valueOf(pdVar.f243345d)) && oy0.f.a(Integer.valueOf(this.f243346e), Integer.valueOf(pdVar.f243346e)) && oy0.f.a(this.f243347f, pdVar.f243347f) && oy0.f.a(Long.valueOf(this.f243348g), Long.valueOf(pdVar.f243348g)) && oy0.f.a(this.f243349h, pdVar.f243349h) && oy0.f.a(this.f243350i, pdVar.f243350i) && oy0.f.a(this.f243351m, pdVar.f243351m) && oy0.f.a(Integer.valueOf(this.f243352n), Integer.valueOf(pdVar.f243352n)) && oy0.f.a(this.f243353o, pdVar.f243353o) && oy0.f.a(this.f243354p, pdVar.f243354p) && oy0.f.a(this.f243355q, pdVar.f243355q) && oy0.f.a(this.f243356r, pdVar.f243356r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243357s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243345d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243346e);
            }
            String str = this.f243347f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.h(4, this.f243348g);
            }
            String str2 = this.f243349h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f243350i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f243351m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            if (zArr[8]) {
                aVar.e(8, this.f243352n);
            }
            String str5 = this.f243353o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            String str6 = this.f243354p;
            if (str6 != null && zArr[10]) {
                aVar.j(10, str6);
            }
            String str7 = this.f243355q;
            if (str7 != null && zArr[11]) {
                aVar.j(11, str7);
            }
            String str8 = this.f243356r;
            if (str8 == null || !zArr[12]) {
                return 0;
            }
            aVar.j(12, str8);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243345d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243346e);
            }
            String str9 = this.f243347f;
            if (str9 != null && zArr[3]) {
                iE += gl5.a.j(3, str9);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f243348g);
            }
            String str10 = this.f243349h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f243350i;
            if (str11 != null && zArr[6]) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f243351m;
            if (str12 != null && zArr[7]) {
                iE += gl5.a.j(7, str12);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f243352n);
            }
            String str13 = this.f243353o;
            if (str13 != null && zArr[9]) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f243354p;
            if (str14 != null && zArr[10]) {
                iE += gl5.a.j(10, str14);
            }
            String str15 = this.f243355q;
            if (str15 != null && zArr[11]) {
                iE += gl5.a.j(11, str15);
            }
            String str16 = this.f243356r;
            return (str16 == null || !zArr[12]) ? iE : iE + gl5.a.j(12, str16);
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
                this.f243345d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243346e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243347f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243348g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243349h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243350i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243351m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243352n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243353o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243354p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243355q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243356r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}

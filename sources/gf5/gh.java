package gf5;

/* loaded from: classes2.dex */
public class gh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240348d;

    /* renamed from: e, reason: collision with root package name */
    public String f240349e;

    /* renamed from: f, reason: collision with root package name */
    public String f240350f;

    /* renamed from: g, reason: collision with root package name */
    public String f240351g;

    /* renamed from: h, reason: collision with root package name */
    public String f240352h;

    /* renamed from: i, reason: collision with root package name */
    public int f240353i;

    /* renamed from: m, reason: collision with root package name */
    public String f240354m;

    /* renamed from: n, reason: collision with root package name */
    public String f240355n;

    /* renamed from: o, reason: collision with root package name */
    public int f240356o;

    /* renamed from: p, reason: collision with root package name */
    public String f240357p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f240358q = new boolean[14];

    static {
        new gh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gh parseFrom(byte[] bArr) {
        return (gh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gh)) {
            return false;
        }
        gh ghVar = (gh) fVar;
        return oy0.f.a(Integer.valueOf(this.f240348d), Integer.valueOf(ghVar.f240348d)) && oy0.f.a(this.f240349e, ghVar.f240349e) && oy0.f.a(this.f240350f, ghVar.f240350f) && oy0.f.a(this.f240351g, ghVar.f240351g) && oy0.f.a(this.f240352h, ghVar.f240352h) && oy0.f.a(Integer.valueOf(this.f240353i), Integer.valueOf(ghVar.f240353i)) && oy0.f.a(this.f240354m, ghVar.f240354m) && oy0.f.a(this.f240355n, ghVar.f240355n) && oy0.f.a(Integer.valueOf(this.f240356o), Integer.valueOf(ghVar.f240356o)) && oy0.f.a(this.f240357p, ghVar.f240357p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240358q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240348d);
            }
            String str = this.f240349e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f240350f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f240351g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f240352h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240353i);
            }
            String str5 = this.f240354m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f240355n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240356o);
            }
            String str7 = this.f240357p;
            if (str7 != null && zArr[13]) {
                aVar.j(13, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240348d) : 0;
            String str8 = this.f240349e;
            if (str8 != null && zArr[2]) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f240350f;
            if (str9 != null && zArr[3]) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f240351g;
            if (str10 != null && zArr[4]) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f240352h;
            if (str11 != null && zArr[5]) {
                iE += gl5.a.j(5, str11);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f240353i);
            }
            String str12 = this.f240354m;
            if (str12 != null && zArr[7]) {
                iE += gl5.a.j(7, str12);
            }
            String str13 = this.f240355n;
            if (str13 != null && zArr[8]) {
                iE += gl5.a.j(8, str13);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f240356o);
            }
            String str14 = this.f240357p;
            return (str14 == null || !zArr[13]) ? iE : iE + gl5.a.j(13, str14);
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
        if (iIntValue == 10) {
            this.f240356o = aVar3.g(iIntValue);
            zArr[10] = true;
            return 0;
        }
        if (iIntValue == 13) {
            this.f240357p = aVar3.k(iIntValue);
            zArr[13] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f240348d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240349e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240350f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240351g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240352h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240353i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240354m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240355n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}

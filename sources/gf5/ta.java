package gf5;

/* loaded from: classes2.dex */
public class ta extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244591d;

    /* renamed from: e, reason: collision with root package name */
    public String f244592e;

    /* renamed from: f, reason: collision with root package name */
    public String f244593f;

    /* renamed from: g, reason: collision with root package name */
    public String f244594g;

    /* renamed from: h, reason: collision with root package name */
    public long f244595h;

    /* renamed from: i, reason: collision with root package name */
    public String f244596i;

    /* renamed from: m, reason: collision with root package name */
    public int f244597m;

    /* renamed from: n, reason: collision with root package name */
    public String f244598n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f244599o = new boolean[9];

    static {
        new ta();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ta parseFrom(byte[] bArr) {
        return (ta) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ta)) {
            return false;
        }
        ta taVar = (ta) fVar;
        return oy0.f.a(this.f244591d, taVar.f244591d) && oy0.f.a(this.f244592e, taVar.f244592e) && oy0.f.a(this.f244593f, taVar.f244593f) && oy0.f.a(this.f244594g, taVar.f244594g) && oy0.f.a(Long.valueOf(this.f244595h), Long.valueOf(taVar.f244595h)) && oy0.f.a(this.f244596i, taVar.f244596i) && oy0.f.a(Integer.valueOf(this.f244597m), Integer.valueOf(taVar.f244597m)) && oy0.f.a(this.f244598n, taVar.f244598n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ta();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244599o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244591d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244592e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244593f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244594g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.h(5, this.f244595h);
            }
            String str5 = this.f244596i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244597m);
            }
            String str6 = this.f244598n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f244591d;
            if (str7 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f244592e;
            if (str8 != null && zArr[2]) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f244593f;
            if (str9 != null && zArr[3]) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f244594g;
            if (str10 != null && zArr[4]) {
                iE += gl5.a.j(4, str10);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f244595h);
            }
            String str11 = this.f244596i;
            if (str11 != null && zArr[6]) {
                iE += gl5.a.j(6, str11);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f244597m);
            }
            String str12 = this.f244598n;
            return (str12 == null || !zArr[8]) ? iE : iE + gl5.a.j(8, str12);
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
                this.f244591d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244592e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244593f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244594g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244595h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244596i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244597m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244598n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}

package gf5;

/* loaded from: classes2.dex */
public class ss extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244385d;

    /* renamed from: e, reason: collision with root package name */
    public String f244386e;

    /* renamed from: f, reason: collision with root package name */
    public int f244387f;

    /* renamed from: g, reason: collision with root package name */
    public int f244388g;

    /* renamed from: h, reason: collision with root package name */
    public float f244389h;

    /* renamed from: i, reason: collision with root package name */
    public float f244390i;

    /* renamed from: m, reason: collision with root package name */
    public String f244391m;

    /* renamed from: n, reason: collision with root package name */
    public int f244392n;

    /* renamed from: o, reason: collision with root package name */
    public int f244393o;

    /* renamed from: p, reason: collision with root package name */
    public String f244394p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f244395q = new boolean[11];

    static {
        new ss();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ss parseFrom(byte[] bArr) {
        return (ss) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ss)) {
            return false;
        }
        ss ssVar = (ss) fVar;
        return oy0.f.a(this.f244385d, ssVar.f244385d) && oy0.f.a(this.f244386e, ssVar.f244386e) && oy0.f.a(Integer.valueOf(this.f244387f), Integer.valueOf(ssVar.f244387f)) && oy0.f.a(Integer.valueOf(this.f244388g), Integer.valueOf(ssVar.f244388g)) && oy0.f.a(Float.valueOf(this.f244389h), Float.valueOf(ssVar.f244389h)) && oy0.f.a(Float.valueOf(this.f244390i), Float.valueOf(ssVar.f244390i)) && oy0.f.a(this.f244391m, ssVar.f244391m) && oy0.f.a(Integer.valueOf(this.f244392n), Integer.valueOf(ssVar.f244392n)) && oy0.f.a(Integer.valueOf(this.f244393o), Integer.valueOf(ssVar.f244393o)) && oy0.f.a(this.f244394p, ssVar.f244394p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ss();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f244395q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244385d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244386e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244387f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244388g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f244389h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f244390i);
            }
            String str3 = this.f244391m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244392n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f244393o);
            }
            String str4 = this.f244394p;
            if (str4 != null && zArr[10]) {
                aVar.j(10, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f244385d;
            if (str5 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f244386e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244387f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f244388g);
            }
            if (zArr[5]) {
                iE += gl5.a.d(5, this.f244389h);
            }
            if (zArr[6]) {
                iE += gl5.a.d(6, this.f244390i);
            }
            String str7 = this.f244391m;
            if (str7 != null && zArr[7]) {
                iE += gl5.a.j(7, str7);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f244392n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f244393o);
            }
            String str8 = this.f244394p;
            return (str8 == null || !zArr[10]) ? iE : iE + gl5.a.j(10, str8);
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
                this.f244385d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244386e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244387f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244388g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244389h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244390i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244391m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244392n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244393o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244394p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}

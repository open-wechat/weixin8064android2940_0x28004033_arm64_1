package gf5;

/* loaded from: classes4.dex */
public class z2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246528d;

    /* renamed from: e, reason: collision with root package name */
    public String f246529e;

    /* renamed from: f, reason: collision with root package name */
    public int f246530f;

    /* renamed from: g, reason: collision with root package name */
    public int f246531g;

    /* renamed from: h, reason: collision with root package name */
    public int f246532h;

    /* renamed from: i, reason: collision with root package name */
    public int f246533i;

    /* renamed from: m, reason: collision with root package name */
    public int f246534m;

    /* renamed from: n, reason: collision with root package name */
    public String f246535n;

    /* renamed from: o, reason: collision with root package name */
    public String f246536o;

    /* renamed from: p, reason: collision with root package name */
    public String f246537p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f246538q = new boolean[11];

    static {
        new z2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z2 parseFrom(byte[] bArr) {
        return (z2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) fVar;
        return oy0.f.a(this.f246528d, z2Var.f246528d) && oy0.f.a(this.f246529e, z2Var.f246529e) && oy0.f.a(Integer.valueOf(this.f246530f), Integer.valueOf(z2Var.f246530f)) && oy0.f.a(Integer.valueOf(this.f246531g), Integer.valueOf(z2Var.f246531g)) && oy0.f.a(Integer.valueOf(this.f246532h), Integer.valueOf(z2Var.f246532h)) && oy0.f.a(Integer.valueOf(this.f246533i), Integer.valueOf(z2Var.f246533i)) && oy0.f.a(Integer.valueOf(this.f246534m), Integer.valueOf(z2Var.f246534m)) && oy0.f.a(this.f246535n, z2Var.f246535n) && oy0.f.a(this.f246536o, z2Var.f246536o) && oy0.f.a(this.f246537p, z2Var.f246537p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f246538q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246528d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246529e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246530f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f246531g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246532h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246533i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f246534m);
            }
            String str3 = this.f246535n;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            String str4 = this.f246536o;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            String str5 = this.f246537p;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f246528d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f246529e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f246530f);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f246531g);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f246532h);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f246533i);
            }
            if (zArr[7]) {
                iJ += gl5.a.e(7, this.f246534m);
            }
            String str8 = this.f246535n;
            if (str8 != null && zArr[8]) {
                iJ += gl5.a.j(8, str8);
            }
            String str9 = this.f246536o;
            if (str9 != null && zArr[9]) {
                iJ += gl5.a.j(9, str9);
            }
            String str10 = this.f246537p;
            return (str10 == null || !zArr[10]) ? iJ : iJ + gl5.a.j(10, str10);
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
                this.f246528d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246529e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246530f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246531g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246532h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246533i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246534m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246535n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246536o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246537p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}

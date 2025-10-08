package gf5;

/* loaded from: classes9.dex */
public class e4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239506d;

    /* renamed from: e, reason: collision with root package name */
    public String f239507e;

    /* renamed from: f, reason: collision with root package name */
    public String f239508f;

    /* renamed from: g, reason: collision with root package name */
    public String f239509g;

    /* renamed from: h, reason: collision with root package name */
    public String f239510h;

    /* renamed from: i, reason: collision with root package name */
    public int f239511i;

    /* renamed from: m, reason: collision with root package name */
    public int f239512m;

    /* renamed from: n, reason: collision with root package name */
    public int f239513n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f239514o = new boolean[9];

    static {
        new e4();
    }

    public String b() {
        return this.f239514o[3] ? this.f239508f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public e4 parseFrom(byte[] bArr) {
        return (e4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) fVar;
        return oy0.f.a(this.f239506d, e4Var.f239506d) && oy0.f.a(this.f239507e, e4Var.f239507e) && oy0.f.a(this.f239508f, e4Var.f239508f) && oy0.f.a(this.f239509g, e4Var.f239509g) && oy0.f.a(this.f239510h, e4Var.f239510h) && oy0.f.a(Integer.valueOf(this.f239511i), Integer.valueOf(e4Var.f239511i)) && oy0.f.a(Integer.valueOf(this.f239512m), Integer.valueOf(e4Var.f239512m)) && oy0.f.a(Integer.valueOf(this.f239513n), Integer.valueOf(e4Var.f239513n));
    }

    public String getNickname() {
        return this.f239514o[4] ? this.f239509g : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239514o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239506d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239507e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239508f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239509g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f239510h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239511i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239512m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f239513n);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f239506d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f239507e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f239508f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f239509g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f239510h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239511i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239512m);
            }
            return zArr[8] ? iE + gl5.a.e(8, this.f239513n) : iE;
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
                this.f239506d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239507e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239508f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239509g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239510h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239511i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239512m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239513n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}

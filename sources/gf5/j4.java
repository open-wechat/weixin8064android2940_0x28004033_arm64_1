package gf5;

/* loaded from: classes9.dex */
public class j4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241203d;

    /* renamed from: e, reason: collision with root package name */
    public String f241204e;

    /* renamed from: f, reason: collision with root package name */
    public String f241205f;

    /* renamed from: g, reason: collision with root package name */
    public String f241206g;

    /* renamed from: h, reason: collision with root package name */
    public String f241207h;

    /* renamed from: i, reason: collision with root package name */
    public String f241208i;

    /* renamed from: m, reason: collision with root package name */
    public int f241209m;

    /* renamed from: n, reason: collision with root package name */
    public int f241210n;

    /* renamed from: o, reason: collision with root package name */
    public int f241211o;

    /* renamed from: p, reason: collision with root package name */
    public int f241212p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f241213q = new boolean[13];

    static {
        new j4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j4 parseFrom(byte[] bArr) {
        return (j4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) fVar;
        return oy0.f.a(this.f241203d, j4Var.f241203d) && oy0.f.a(this.f241204e, j4Var.f241204e) && oy0.f.a(this.f241205f, j4Var.f241205f) && oy0.f.a(this.f241206g, j4Var.f241206g) && oy0.f.a(this.f241207h, j4Var.f241207h) && oy0.f.a(this.f241208i, j4Var.f241208i) && oy0.f.a(Integer.valueOf(this.f241209m), Integer.valueOf(j4Var.f241209m)) && oy0.f.a(Integer.valueOf(this.f241210n), Integer.valueOf(j4Var.f241210n)) && oy0.f.a(Integer.valueOf(this.f241211o), Integer.valueOf(j4Var.f241211o)) && oy0.f.a(Integer.valueOf(this.f241212p), Integer.valueOf(j4Var.f241212p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f241213q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241203d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241204e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241205f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f241206g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f241207h;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f241208i;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241209m);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241210n);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241211o);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241212p);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f241203d;
            if (str7 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f241204e;
            if (str8 != null && zArr[2]) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f241205f;
            if (str9 != null && zArr[3]) {
                iE += gl5.a.j(3, str9);
            }
            String str10 = this.f241206g;
            if (str10 != null && zArr[4]) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f241207h;
            if (str11 != null && zArr[7]) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f241208i;
            if (str12 != null && zArr[8]) {
                iE += gl5.a.j(8, str12);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f241209m);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f241210n);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f241211o);
            }
            return zArr[12] ? iE + gl5.a.e(12, this.f241212p) : iE;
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
                this.f241203d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241204e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241205f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241206g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
            case 6:
            default:
                return -1;
            case 7:
                this.f241207h = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241208i = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241209m = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241210n = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241211o = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241212p = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
        }
    }
}

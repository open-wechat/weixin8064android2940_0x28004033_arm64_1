package gf5;

/* loaded from: classes2.dex */
public class ea0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239592d;

    /* renamed from: e, reason: collision with root package name */
    public String f239593e;

    /* renamed from: f, reason: collision with root package name */
    public String f239594f;

    /* renamed from: g, reason: collision with root package name */
    public int f239595g;

    /* renamed from: h, reason: collision with root package name */
    public int f239596h;

    /* renamed from: i, reason: collision with root package name */
    public String f239597i;

    /* renamed from: m, reason: collision with root package name */
    public String f239598m;

    /* renamed from: n, reason: collision with root package name */
    public String f239599n;

    /* renamed from: o, reason: collision with root package name */
    public String f239600o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f239601p = new boolean[10];

    static {
        new ea0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ea0 parseFrom(byte[] bArr) {
        return (ea0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ea0)) {
            return false;
        }
        ea0 ea0Var = (ea0) fVar;
        return oy0.f.a(Integer.valueOf(this.f239592d), Integer.valueOf(ea0Var.f239592d)) && oy0.f.a(this.f239593e, ea0Var.f239593e) && oy0.f.a(this.f239594f, ea0Var.f239594f) && oy0.f.a(Integer.valueOf(this.f239595g), Integer.valueOf(ea0Var.f239595g)) && oy0.f.a(Integer.valueOf(this.f239596h), Integer.valueOf(ea0Var.f239596h)) && oy0.f.a(this.f239597i, ea0Var.f239597i) && oy0.f.a(this.f239598m, ea0Var.f239598m) && oy0.f.a(this.f239599n, ea0Var.f239599n) && oy0.f.a(this.f239600o, ea0Var.f239600o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ea0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239601p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239592d);
            }
            String str = this.f239593e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f239594f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239595g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239596h);
            }
            String str3 = this.f239597i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f239598m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            String str5 = this.f239599n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f239600o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239592d) : 0;
            String str7 = this.f239593e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f239594f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239595g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239596h);
            }
            String str9 = this.f239597i;
            if (str9 != null && zArr[6]) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f239598m;
            if (str10 != null && zArr[7]) {
                iE += gl5.a.j(7, str10);
            }
            String str11 = this.f239599n;
            if (str11 != null && zArr[8]) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f239600o;
            return (str12 == null || !zArr[9]) ? iE : iE + gl5.a.j(9, str12);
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
                this.f239592d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239593e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239594f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239595g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239596h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239597i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239598m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239599n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239600o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}

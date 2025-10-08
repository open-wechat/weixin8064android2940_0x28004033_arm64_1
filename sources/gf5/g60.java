package gf5;

/* loaded from: classes2.dex */
public class g60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240251d;

    /* renamed from: e, reason: collision with root package name */
    public int f240252e;

    /* renamed from: f, reason: collision with root package name */
    public int f240253f;

    /* renamed from: g, reason: collision with root package name */
    public int f240254g;

    /* renamed from: h, reason: collision with root package name */
    public int f240255h;

    /* renamed from: i, reason: collision with root package name */
    public String f240256i;

    /* renamed from: m, reason: collision with root package name */
    public String f240257m;

    /* renamed from: n, reason: collision with root package name */
    public String f240258n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f240259o = new boolean[9];

    static {
        new g60();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g60)) {
            return false;
        }
        g60 g60Var = (g60) fVar;
        return oy0.f.a(this.f240251d, g60Var.f240251d) && oy0.f.a(Integer.valueOf(this.f240252e), Integer.valueOf(g60Var.f240252e)) && oy0.f.a(Integer.valueOf(this.f240253f), Integer.valueOf(g60Var.f240253f)) && oy0.f.a(Integer.valueOf(this.f240254g), Integer.valueOf(g60Var.f240254g)) && oy0.f.a(Integer.valueOf(this.f240255h), Integer.valueOf(g60Var.f240255h)) && oy0.f.a(this.f240256i, g60Var.f240256i) && oy0.f.a(this.f240257m, g60Var.f240257m) && oy0.f.a(this.f240258n, g60Var.f240258n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240259o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240251d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240252e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240253f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240254g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240255h);
            }
            String str2 = this.f240256i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f240257m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f240258n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f240251d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f240252e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f240253f);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f240254g);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f240255h);
            }
            String str6 = this.f240256i;
            if (str6 != null && zArr[6]) {
                iJ += gl5.a.j(6, str6);
            }
            String str7 = this.f240257m;
            if (str7 != null && zArr[7]) {
                iJ += gl5.a.j(7, str7);
            }
            String str8 = this.f240258n;
            return (str8 == null || !zArr[8]) ? iJ : iJ + gl5.a.j(8, str8);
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
                this.f240251d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240252e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240253f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240254g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240255h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240256i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240257m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240258n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g60) super.parseFrom(bArr);
    }
}

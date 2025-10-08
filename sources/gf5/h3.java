package gf5;

/* loaded from: classes4.dex */
public class h3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240518d;

    /* renamed from: e, reason: collision with root package name */
    public String f240519e;

    /* renamed from: f, reason: collision with root package name */
    public String f240520f;

    /* renamed from: g, reason: collision with root package name */
    public String f240521g;

    /* renamed from: h, reason: collision with root package name */
    public int f240522h;

    /* renamed from: i, reason: collision with root package name */
    public int f240523i;

    /* renamed from: m, reason: collision with root package name */
    public int f240524m;

    /* renamed from: n, reason: collision with root package name */
    public int f240525n;

    /* renamed from: o, reason: collision with root package name */
    public int f240526o;

    /* renamed from: p, reason: collision with root package name */
    public int f240527p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f240528q = new boolean[11];

    static {
        new h3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h3 parseFrom(byte[] bArr) {
        return (h3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) fVar;
        return oy0.f.a(this.f240518d, h3Var.f240518d) && oy0.f.a(this.f240519e, h3Var.f240519e) && oy0.f.a(this.f240520f, h3Var.f240520f) && oy0.f.a(this.f240521g, h3Var.f240521g) && oy0.f.a(Integer.valueOf(this.f240522h), Integer.valueOf(h3Var.f240522h)) && oy0.f.a(Integer.valueOf(this.f240523i), Integer.valueOf(h3Var.f240523i)) && oy0.f.a(Integer.valueOf(this.f240524m), Integer.valueOf(h3Var.f240524m)) && oy0.f.a(Integer.valueOf(this.f240525n), Integer.valueOf(h3Var.f240525n)) && oy0.f.a(Integer.valueOf(this.f240526o), Integer.valueOf(h3Var.f240526o)) && oy0.f.a(Integer.valueOf(this.f240527p), Integer.valueOf(h3Var.f240527p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240528q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240518d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240519e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240520f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240521g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240522h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240523i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240524m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f240525n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f240526o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240527p);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f240518d;
            if (str5 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f240519e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f240520f;
            if (str7 != null && zArr[3]) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f240521g;
            if (str8 != null && zArr[4]) {
                iE += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f240522h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f240523i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f240524m);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f240525n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f240526o);
            }
            return zArr[10] ? iE + gl5.a.e(10, this.f240527p) : iE;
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
                this.f240518d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240519e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240520f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240521g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240522h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240523i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240524m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240525n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240526o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240527p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}

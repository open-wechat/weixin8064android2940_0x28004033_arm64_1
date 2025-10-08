package gf5;

/* loaded from: classes2.dex */
public class k10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241484d;

    /* renamed from: e, reason: collision with root package name */
    public String f241485e;

    /* renamed from: f, reason: collision with root package name */
    public int f241486f;

    /* renamed from: g, reason: collision with root package name */
    public int f241487g;

    /* renamed from: h, reason: collision with root package name */
    public int f241488h;

    /* renamed from: i, reason: collision with root package name */
    public int f241489i;

    /* renamed from: m, reason: collision with root package name */
    public String f241490m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f241491n = new boolean[8];

    static {
        new k10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k10 parseFrom(byte[] bArr) {
        return (k10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k10)) {
            return false;
        }
        k10 k10Var = (k10) fVar;
        return oy0.f.a(this.f241484d, k10Var.f241484d) && oy0.f.a(this.f241485e, k10Var.f241485e) && oy0.f.a(Integer.valueOf(this.f241486f), Integer.valueOf(k10Var.f241486f)) && oy0.f.a(Integer.valueOf(this.f241487g), Integer.valueOf(k10Var.f241487g)) && oy0.f.a(Integer.valueOf(this.f241488h), Integer.valueOf(k10Var.f241488h)) && oy0.f.a(Integer.valueOf(this.f241489i), Integer.valueOf(k10Var.f241489i)) && oy0.f.a(this.f241490m, k10Var.f241490m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f241491n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241484d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241485e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241486f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241487g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241488h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241489i);
            }
            String str3 = this.f241490m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f241484d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f241485e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241486f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f241487g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f241488h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f241489i);
            }
            String str6 = this.f241490m;
            return (str6 == null || !zArr[7]) ? iE : iE + gl5.a.j(7, str6);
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
                this.f241484d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241485e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241486f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241487g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241488h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241489i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241490m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}

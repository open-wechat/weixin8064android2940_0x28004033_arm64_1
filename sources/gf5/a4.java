package gf5;

/* loaded from: classes4.dex */
public class a4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238133d;

    /* renamed from: e, reason: collision with root package name */
    public long f238134e;

    /* renamed from: f, reason: collision with root package name */
    public long f238135f;

    /* renamed from: g, reason: collision with root package name */
    public long f238136g;

    /* renamed from: h, reason: collision with root package name */
    public z3 f238137h;

    /* renamed from: i, reason: collision with root package name */
    public String f238138i;

    /* renamed from: m, reason: collision with root package name */
    public int f238139m;

    /* renamed from: n, reason: collision with root package name */
    public String f238140n;

    /* renamed from: o, reason: collision with root package name */
    public long f238141o;

    /* renamed from: p, reason: collision with root package name */
    public long f238142p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f238143q = new boolean[11];

    static {
        new a4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a4 parseFrom(byte[] bArr) {
        return (a4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) fVar;
        return oy0.f.a(Long.valueOf(this.f238133d), Long.valueOf(a4Var.f238133d)) && oy0.f.a(Long.valueOf(this.f238134e), Long.valueOf(a4Var.f238134e)) && oy0.f.a(Long.valueOf(this.f238135f), Long.valueOf(a4Var.f238135f)) && oy0.f.a(Long.valueOf(this.f238136g), Long.valueOf(a4Var.f238136g)) && oy0.f.a(this.f238137h, a4Var.f238137h) && oy0.f.a(this.f238138i, a4Var.f238138i) && oy0.f.a(Integer.valueOf(this.f238139m), Integer.valueOf(a4Var.f238139m)) && oy0.f.a(this.f238140n, a4Var.f238140n) && oy0.f.a(Long.valueOf(this.f238141o), Long.valueOf(a4Var.f238141o)) && oy0.f.a(Long.valueOf(this.f238142p), Long.valueOf(a4Var.f238142p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238143q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238133d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238134e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f238135f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f238136g);
            }
            z3 z3Var = this.f238137h;
            if (z3Var != null && zArr[5]) {
                aVar.e(5, z3Var.f246548d);
            }
            String str = this.f238138i;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238139m);
            }
            String str2 = this.f238140n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            if (zArr[9]) {
                aVar.h(9, this.f238141o);
            }
            if (zArr[10]) {
                aVar.h(10, this.f238142p);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238133d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f238134e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f238135f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f238136g);
            }
            z3 z3Var2 = this.f238137h;
            if (z3Var2 != null && zArr[5]) {
                iH += gl5.a.e(5, z3Var2.f246548d);
            }
            String str3 = this.f238138i;
            if (str3 != null && zArr[6]) {
                iH += gl5.a.j(6, str3);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f238139m);
            }
            String str4 = this.f238140n;
            if (str4 != null && zArr[8]) {
                iH += gl5.a.j(8, str4);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f238141o);
            }
            return zArr[10] ? iH + gl5.a.h(10, this.f238142p) : iH;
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
                this.f238133d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238134e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238135f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238136g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238137h = z3.a(aVar3.g(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f238138i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238139m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238140n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238141o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238142p = aVar3.i(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}

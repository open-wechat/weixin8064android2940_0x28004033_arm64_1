package gf5;

/* loaded from: classes2.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f239770d;

    /* renamed from: e, reason: collision with root package name */
    public int f239771e;

    /* renamed from: f, reason: collision with root package name */
    public int f239772f;

    /* renamed from: g, reason: collision with root package name */
    public int f239773g;

    /* renamed from: h, reason: collision with root package name */
    public int f239774h;

    /* renamed from: i, reason: collision with root package name */
    public int f239775i;

    /* renamed from: m, reason: collision with root package name */
    public int f239776m;

    /* renamed from: n, reason: collision with root package name */
    public long f239777n;

    /* renamed from: o, reason: collision with root package name */
    public int f239778o;

    /* renamed from: p, reason: collision with root package name */
    public int f239779p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f239780q = new boolean[11];

    static {
        new f();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f parseFrom(byte[] bArr) {
        return (f) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(Integer.valueOf(this.f239770d), Integer.valueOf(fVar2.f239770d)) && oy0.f.a(Integer.valueOf(this.f239771e), Integer.valueOf(fVar2.f239771e)) && oy0.f.a(Integer.valueOf(this.f239772f), Integer.valueOf(fVar2.f239772f)) && oy0.f.a(Integer.valueOf(this.f239773g), Integer.valueOf(fVar2.f239773g)) && oy0.f.a(Integer.valueOf(this.f239774h), Integer.valueOf(fVar2.f239774h)) && oy0.f.a(Integer.valueOf(this.f239775i), Integer.valueOf(fVar2.f239775i)) && oy0.f.a(Integer.valueOf(this.f239776m), Integer.valueOf(fVar2.f239776m)) && oy0.f.a(Long.valueOf(this.f239777n), Long.valueOf(fVar2.f239777n)) && oy0.f.a(Integer.valueOf(this.f239778o), Integer.valueOf(fVar2.f239778o)) && oy0.f.a(Integer.valueOf(this.f239779p), Integer.valueOf(fVar2.f239779p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239780q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239770d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239771e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239772f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239773g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239774h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239775i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f239776m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f239777n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f239778o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f239779p);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239770d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239771e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239772f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f239773g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f239774h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239775i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f239776m);
            }
            if (zArr[8]) {
                iE += gl5.a.h(8, this.f239777n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f239778o);
            }
            return zArr[10] ? iE + gl5.a.e(10, this.f239779p) : iE;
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
                this.f239770d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239771e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239772f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239773g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239774h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239775i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239776m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f239777n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239778o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f239779p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}

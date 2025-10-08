package gf5;

/* loaded from: classes2.dex */
public class r50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public double f243907d;

    /* renamed from: e, reason: collision with root package name */
    public double f243908e;

    /* renamed from: f, reason: collision with root package name */
    public double f243909f;

    /* renamed from: g, reason: collision with root package name */
    public double f243910g;

    /* renamed from: h, reason: collision with root package name */
    public int f243911h;

    /* renamed from: i, reason: collision with root package name */
    public int f243912i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f243913m = new boolean[7];

    static {
        new r50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r50 parseFrom(byte[] bArr) {
        return (r50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r50)) {
            return false;
        }
        r50 r50Var = (r50) fVar;
        return oy0.f.a(Double.valueOf(this.f243907d), Double.valueOf(r50Var.f243907d)) && oy0.f.a(Double.valueOf(this.f243908e), Double.valueOf(r50Var.f243908e)) && oy0.f.a(Double.valueOf(this.f243909f), Double.valueOf(r50Var.f243909f)) && oy0.f.a(Double.valueOf(this.f243910g), Double.valueOf(r50Var.f243910g)) && oy0.f.a(Integer.valueOf(this.f243911h), Integer.valueOf(r50Var.f243911h)) && oy0.f.a(Integer.valueOf(this.f243912i), Integer.valueOf(r50Var.f243912i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243913m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.c(1, this.f243907d);
            }
            if (zArr[2]) {
                aVar.c(2, this.f243908e);
            }
            if (zArr[3]) {
                aVar.c(3, this.f243909f);
            }
            if (zArr[4]) {
                aVar.c(4, this.f243910g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243911h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243912i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = zArr[1] ? 0 + gl5.a.c(1, this.f243907d) : 0;
            if (zArr[2]) {
                iC += gl5.a.c(2, this.f243908e);
            }
            if (zArr[3]) {
                iC += gl5.a.c(3, this.f243909f);
            }
            if (zArr[4]) {
                iC += gl5.a.c(4, this.f243910g);
            }
            if (zArr[5]) {
                iC += gl5.a.e(5, this.f243911h);
            }
            return zArr[6] ? iC + gl5.a.e(6, this.f243912i) : iC;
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
                this.f243907d = aVar3.e(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243908e = aVar3.e(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243909f = aVar3.e(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243910g = aVar3.e(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243911h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243912i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}

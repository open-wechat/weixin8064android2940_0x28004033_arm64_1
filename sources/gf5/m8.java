package gf5;

/* loaded from: classes4.dex */
public class m8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242244d;

    /* renamed from: e, reason: collision with root package name */
    public int f242245e;

    /* renamed from: f, reason: collision with root package name */
    public int f242246f;

    /* renamed from: g, reason: collision with root package name */
    public int f242247g;

    /* renamed from: h, reason: collision with root package name */
    public int f242248h;

    /* renamed from: i, reason: collision with root package name */
    public int f242249i;

    /* renamed from: m, reason: collision with root package name */
    public int f242250m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f242251n = new boolean[8];

    static {
        new m8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m8 parseFrom(byte[] bArr) {
        return (m8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) fVar;
        return oy0.f.a(Integer.valueOf(this.f242244d), Integer.valueOf(m8Var.f242244d)) && oy0.f.a(Integer.valueOf(this.f242245e), Integer.valueOf(m8Var.f242245e)) && oy0.f.a(Integer.valueOf(this.f242246f), Integer.valueOf(m8Var.f242246f)) && oy0.f.a(Integer.valueOf(this.f242247g), Integer.valueOf(m8Var.f242247g)) && oy0.f.a(Integer.valueOf(this.f242248h), Integer.valueOf(m8Var.f242248h)) && oy0.f.a(Integer.valueOf(this.f242249i), Integer.valueOf(m8Var.f242249i)) && oy0.f.a(Integer.valueOf(this.f242250m), Integer.valueOf(m8Var.f242250m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242251n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242244d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242245e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242246f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242247g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242248h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f242249i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f242250m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242244d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242245e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242246f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f242247g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f242248h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f242249i);
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f242250m) : iE;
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
                this.f242244d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242245e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242246f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242247g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242248h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242249i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242250m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}

package gf5;

/* loaded from: classes4.dex */
public class n4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242639d;

    /* renamed from: e, reason: collision with root package name */
    public int f242640e;

    /* renamed from: f, reason: collision with root package name */
    public int f242641f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f242642g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242643h = new boolean[5];

    static {
        new n4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n4 parseFrom(byte[] bArr) {
        return (n4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) fVar;
        return oy0.f.a(Integer.valueOf(this.f242639d), Integer.valueOf(n4Var.f242639d)) && oy0.f.a(Integer.valueOf(this.f242640e), Integer.valueOf(n4Var.f242640e)) && oy0.f.a(Integer.valueOf(this.f242641f), Integer.valueOf(n4Var.f242641f)) && oy0.f.a(Boolean.valueOf(this.f242642g), Boolean.valueOf(n4Var.f242642g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242643h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242639d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242640e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242641f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f242642g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f242639d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242640e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242641f);
            }
            return zArr[4] ? iE + gl5.a.a(4, this.f242642g) : iE;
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
        if (iIntValue == 1) {
            this.f242639d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242640e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242641f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f242642g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }
}

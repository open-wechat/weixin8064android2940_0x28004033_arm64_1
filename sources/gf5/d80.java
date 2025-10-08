package gf5;

/* loaded from: classes3.dex */
public class d80 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final d80 f239248h = new d80();

    /* renamed from: d, reason: collision with root package name */
    public int f239249d;

    /* renamed from: e, reason: collision with root package name */
    public int f239250e;

    /* renamed from: f, reason: collision with root package name */
    public int f239251f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f239252g = new boolean[4];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d80)) {
            return false;
        }
        d80 d80Var = (d80) fVar;
        return oy0.f.a(Integer.valueOf(this.f239249d), Integer.valueOf(d80Var.f239249d)) && oy0.f.a(Integer.valueOf(this.f239250e), Integer.valueOf(d80Var.f239250e)) && oy0.f.a(Integer.valueOf(this.f239251f), Integer.valueOf(d80Var.f239251f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239252g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f239249d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239250e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239251f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f239249d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f239250e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f239251f) : iE;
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
            this.f239249d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239250e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f239251f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (d80) super.parseFrom(bArr);
    }
}

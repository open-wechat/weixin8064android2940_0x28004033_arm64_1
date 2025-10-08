package gf5;

/* loaded from: classes2.dex */
public class j10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241169d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f241170e;

    /* renamed from: f, reason: collision with root package name */
    public int f241171f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241172g = new boolean[4];

    static {
        new j10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j10 parseFrom(byte[] bArr) {
        return (j10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j10)) {
            return false;
        }
        j10 j10Var = (j10) fVar;
        return oy0.f.a(this.f241169d, j10Var.f241169d) && oy0.f.a(Boolean.valueOf(this.f241170e), Boolean.valueOf(j10Var.f241170e)) && oy0.f.a(Integer.valueOf(this.f241171f), Integer.valueOf(j10Var.f241171f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241172g;
        int iA = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241169d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f241170e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241171f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241169d;
            if (str2 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f241170e);
            }
            return zArr[3] ? iA + gl5.a.e(3, this.f241171f) : iA;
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
            this.f241169d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241170e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f241171f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}

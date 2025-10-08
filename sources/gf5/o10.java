package gf5;

/* loaded from: classes2.dex */
public class o10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f242875d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f242876e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f242877f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f242878g = new boolean[4];

    static {
        new o10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o10 parseFrom(byte[] bArr) {
        return (o10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o10)) {
            return false;
        }
        o10 o10Var = (o10) fVar;
        return oy0.f.a(Boolean.valueOf(this.f242875d), Boolean.valueOf(o10Var.f242875d)) && oy0.f.a(Boolean.valueOf(this.f242876e), Boolean.valueOf(o10Var.f242876e)) && oy0.f.a(Boolean.valueOf(this.f242877f), Boolean.valueOf(o10Var.f242877f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242878g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f242875d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f242876e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f242877f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f242875d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f242876e);
            }
            return zArr[3] ? iA + gl5.a.a(3, this.f242877f) : iA;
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
            this.f242875d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242876e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f242877f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }
}

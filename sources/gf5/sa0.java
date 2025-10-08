package gf5;

/* loaded from: classes2.dex */
public class sa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244224d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244225e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244226f = new boolean[3];

    static {
        new sa0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sa0 parseFrom(byte[] bArr) {
        return (sa0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sa0)) {
            return false;
        }
        sa0 sa0Var = (sa0) fVar;
        return oy0.f.a(Long.valueOf(this.f244224d), Long.valueOf(sa0Var.f244224d)) && oy0.f.a(this.f244225e, sa0Var.f244225e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244226f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244224d);
            }
            com.tencent.mm.protobuf.g gVar = this.f244225e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244224d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f244225e;
            return (gVar2 == null || !zArr[2]) ? iH : iH + gl5.a.b(2, gVar2);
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
            this.f244224d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f244225e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}

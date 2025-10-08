package gf5;

/* loaded from: classes2.dex */
public class pz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243502d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f243503e = new boolean[2];

    static {
        new pz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pz parseFrom(byte[] bArr) {
        return (pz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof pz) && oy0.f.a(Integer.valueOf(this.f243502d), Integer.valueOf(((pz) fVar).f243502d));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243503e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243502d);
            }
            return 0;
        }
        if (i16 == 1) {
            if (zArr[1]) {
                return 0 + gl5.a.e(1, this.f243502d);
            }
            return 0;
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
        if (iIntValue != 1) {
            return -1;
        }
        this.f243502d = aVar3.g(iIntValue);
        zArr[1] = true;
        return 0;
    }
}

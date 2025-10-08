package gf5;

/* loaded from: classes2.dex */
public class jg extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241314d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f241315e = new boolean[2];

    static {
        new jg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jg parseFrom(byte[] bArr) {
        return (jg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof jg) && oy0.f.a(Integer.valueOf(this.f241314d), Integer.valueOf(((jg) fVar).f241314d));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241315e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241314d);
            }
            return 0;
        }
        if (i16 == 1) {
            if (zArr[1]) {
                return 0 + gl5.a.e(1, this.f241314d);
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
        this.f241314d = aVar3.g(iIntValue);
        zArr[1] = true;
        return 0;
    }
}

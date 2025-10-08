package gf5;

/* loaded from: classes2.dex */
public class jt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f241411d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f241412e = new boolean[5];

    static {
        new jt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jt parseFrom(byte[] bArr) {
        return (jt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof jt) && oy0.f.a(Boolean.valueOf(this.f241411d), Boolean.valueOf(((jt) fVar).f241411d));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241412e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[4]) {
                aVar.a(4, this.f241411d);
            }
            return 0;
        }
        if (i16 == 1) {
            if (zArr[4]) {
                return 0 + gl5.a.a(4, this.f241411d);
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
        if (iIntValue != 4) {
            return -1;
        }
        this.f241411d = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }
}

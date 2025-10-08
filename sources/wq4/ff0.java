package wq4;

/* loaded from: classes4.dex */
public class ff0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f399018d;

    static {
        new ff0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ff0 parseFrom(byte[] bArr) {
        return (ff0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof ff0) && oy0.f.a(Long.valueOf(this.f399018d), Long.valueOf(((ff0) fVar).f399018d));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ff0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).h(1, this.f399018d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f399018d) + 0;
        }
        if (i16 == 2) {
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        this.f399018d = aVar2.i(iIntValue);
        return 0;
    }
}

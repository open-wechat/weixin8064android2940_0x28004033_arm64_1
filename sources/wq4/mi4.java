package wq4;

/* loaded from: classes4.dex */
public class mi4 extends com.tencent.mm.protobuf.f {
    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mi4)) {
            return false;
        }
        return true;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            return 0;
        }
        if (i16 == 1) {
            return 0;
        }
        if (i16 != 2) {
            if (i16 == 3) {
                ((Integer) objArr[2]).intValue();
            }
            return -1;
        }
        hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
        for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
            if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                aVar.b();
            }
        }
        return 0;
    }
}

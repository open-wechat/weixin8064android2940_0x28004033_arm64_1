package wq4;

/* loaded from: classes8.dex */
public class wh extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f413385d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof wh) && oy0.f.a(Integer.valueOf(this.f413385d), Integer.valueOf(((wh) fVar).f413385d));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).e(1, this.f413385d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413385d) + 0;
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
        wh whVar = (wh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        whVar.f413385d = aVar2.g(iIntValue);
        return 0;
    }
}

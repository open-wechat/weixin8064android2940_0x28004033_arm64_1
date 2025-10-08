package wq4;

/* loaded from: classes2.dex */
public class i54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f401344d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof i54) && oy0.f.a(Integer.valueOf(this.f401344d), Integer.valueOf(((i54) fVar).f401344d));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).e(1, this.f401344d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f401344d) + 0;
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
        i54 i54Var = (i54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        i54Var.f401344d = aVar2.g(iIntValue);
        return 0;
    }
}

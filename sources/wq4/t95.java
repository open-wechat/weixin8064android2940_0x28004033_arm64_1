package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class t95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f410597d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof t95) && oy0.f.a(this.f410597d, ((t95) fVar).f410597d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 2, this.f410597d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 2, this.f410597d) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410597d.clear();
            hl5.a aVar = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        t95 t95Var = (t95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        t95Var.f410597d.add(Integer.valueOf(aVar2.g(iIntValue)));
        return 0;
    }
}

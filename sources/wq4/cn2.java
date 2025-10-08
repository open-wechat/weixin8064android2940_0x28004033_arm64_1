package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cn2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f396587d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof cn2) && oy0.f.a(this.f396587d, ((cn2) fVar).f396587d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396587d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(2, 6, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(2, 6, linkedList) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        cn2 cn2Var = (cn2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 2) {
            return -1;
        }
        cn2Var.f396587d.add(aVar2.d(iIntValue));
        return 0;
    }
}

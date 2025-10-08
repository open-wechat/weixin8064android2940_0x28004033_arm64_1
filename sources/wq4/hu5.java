package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hu5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f401075d = new LinkedList();

    static {
        new hu5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public hu5 parseFrom(byte[] bArr) {
        return (hu5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof hu5) && oy0.f.a(this.f401075d, ((hu5) fVar).f401075d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hu5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401075d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0;
        }
        if (i16 == 2) {
            linkedList.clear();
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
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            iu5 iu5Var = new iu5();
            if (bArr != null && bArr.length > 0) {
                iu5Var.parseFrom(bArr);
            }
            linkedList.add(iu5Var);
        }
        return 0;
    }
}

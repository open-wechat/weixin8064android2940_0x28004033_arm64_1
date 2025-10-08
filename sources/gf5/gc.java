package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gc extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f240301d = new LinkedList();

    /* renamed from: e */
    public final boolean[] f240302e = new boolean[2];

    static {
        new gc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public gc parseFrom(byte[] bArr) {
        return (gc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof gc) && oy0.f.a(this.f240301d, ((gc) fVar).f240301d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240301d;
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
            td tdVar = new td();
            if (bArr != null && bArr.length > 0) {
                tdVar.parseFrom(bArr);
            }
            linkedList.add(tdVar);
        }
        this.f240302e[1] = true;
        return 0;
    }
}

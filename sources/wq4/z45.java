package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class z45 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f415734d = new LinkedList();

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f415735e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z45)) {
            return false;
        }
        z45 z45Var = (z45) fVar;
        return oy0.f.a(this.f415734d, z45Var.f415734d) && oy0.f.a(this.f415735e, z45Var.f415735e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415734d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f415735e;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f415735e;
            return gVar2 != null ? iG + gl5.a.b(4, gVar2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        z45 z45Var = (z45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 4) {
                return -1;
            }
            z45Var.f415735e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            a55 a55Var = new a55();
            if (bArr2 != null && bArr2.length > 0) {
                a55Var.parseFrom(bArr2);
            }
            z45Var.f415734d.add(a55Var);
        }
        return 0;
    }
}

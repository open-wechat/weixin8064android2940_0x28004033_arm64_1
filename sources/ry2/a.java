package ry2;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a extends f {

    /* renamed from: d */
    public final LinkedList f350662d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof a) && oy0.f.a(this.f350662d, ((a) fVar).f350662d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f350662d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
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
        a aVar3 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            b bVar = new b();
            if (bArr2 != null && bArr2.length > 0) {
                bVar.parseFrom(bArr2);
            }
            aVar3.f350662d.add(bVar);
        }
        return 0;
    }
}

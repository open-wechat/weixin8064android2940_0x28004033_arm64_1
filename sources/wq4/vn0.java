package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vn0 extends com.tencent.mm.protobuf.f {
    public LinkedList<q66> field_info = new LinkedList<>();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof vn0) && oy0.f.a(this.field_info, ((vn0) fVar).field_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, this.field_info);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.field_info) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.field_info.clear();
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
        vn0 vn0Var = (vn0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            q66 q66Var = new q66();
            if (bArr2 != null && bArr2.length > 0) {
                q66Var.parseFrom(bArr2);
            }
            vn0Var.field_info.add(q66Var);
        }
        return 0;
    }
}

package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rs4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f409250d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof rs4) && oy0.f.a(this.f409250d, ((rs4) fVar).f409250d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, this.f409250d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f409250d) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409250d.clear();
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
        rs4 rs4Var = (rs4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            os4 os4Var = new os4();
            if (bArr2 != null && bArr2.length > 0) {
                os4Var.parseFrom(bArr2);
            }
            rs4Var.f409250d.add(os4Var);
        }
        return 0;
    }
}

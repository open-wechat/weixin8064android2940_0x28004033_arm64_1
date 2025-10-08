package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mg4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f404889d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404890e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mg4)) {
            return false;
        }
        mg4 mg4Var = (mg4) fVar;
        return oy0.f.a(this.BaseResponse, mg4Var.BaseResponse) && oy0.f.a(this.f404889d, mg4Var.f404889d) && oy0.f.a(this.f404890e, mg4Var.f404890e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404890e;
        LinkedList linkedList2 = this.f404889d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 2, linkedList2);
            aVar.g(3, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 2, linkedList2) + gl5.a.g(3, 2, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        mg4 mg4Var = (mg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                mg4Var.f404889d.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            mg4Var.f404890e.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr2 != null && bArr2.length > 0) {
                kdVar3.parseFrom(bArr2);
            }
            mg4Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}

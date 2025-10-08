package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ss4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public u84 f410148d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof ss4) && oy0.f.a(this.f410148d, ((ss4) fVar).f410148d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u84 u84Var = this.f410148d;
            if (u84Var != null) {
                aVar.i(1, u84Var.computeSize());
                this.f410148d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            u84 u84Var2 = this.f410148d;
            if (u84Var2 != null) {
                return 0 + gl5.a.i(1, u84Var2.computeSize());
            }
            return 0;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ss4 ss4Var = (ss4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            u84 u84Var3 = new u84();
            if (bArr != null && bArr.length > 0) {
                u84Var3.parseFrom(bArr);
            }
            ss4Var.f410148d = u84Var3;
        }
        return 0;
    }
}

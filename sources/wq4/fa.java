package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fa extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public q84 f398912d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof fa) && oy0.f.a(this.f398912d, ((fa) fVar).f398912d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q84 q84Var = this.f398912d;
            if (q84Var != null) {
                aVar.i(1, q84Var.computeSize());
                this.f398912d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            q84 q84Var2 = this.f398912d;
            if (q84Var2 != null) {
                return 0 + gl5.a.i(1, q84Var2.computeSize());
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
        fa faVar = (fa) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            q84 q84Var3 = new q84();
            if (bArr != null && bArr.length > 0) {
                q84Var3.parseFrom(bArr);
            }
            faVar.f398912d = q84Var3;
        }
        return 0;
    }
}

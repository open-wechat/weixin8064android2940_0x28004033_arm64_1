package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q65 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public uy6 f408068d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof q65) && oy0.f.a(this.f408068d, ((q65) fVar).f408068d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            uy6 uy6Var = this.f408068d;
            if (uy6Var != null) {
                aVar.i(1, uy6Var.computeSize());
                this.f408068d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            uy6 uy6Var2 = this.f408068d;
            if (uy6Var2 != null) {
                return 0 + gl5.a.i(1, uy6Var2.computeSize());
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
        q65 q65Var = (q65) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            uy6 uy6Var3 = new uy6();
            if (bArr != null && bArr.length > 0) {
                uy6Var3.parseFrom(bArr);
            }
            q65Var.f408068d = uy6Var3;
        }
        return 0;
    }
}

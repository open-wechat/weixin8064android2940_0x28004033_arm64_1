package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class k3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public a6 f386554d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof k3) && oy0.f.a(this.f386554d, ((k3) fVar).f386554d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            a6 a6Var = this.f386554d;
            if (a6Var != null) {
                aVar.i(1, a6Var.computeSize());
                this.f386554d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            a6 a6Var2 = this.f386554d;
            if (a6Var2 != null) {
                return 0 + gl5.a.i(1, a6Var2.computeSize());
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
        k3 k3Var = (k3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            a6 a6Var3 = new a6();
            if (bArr != null && bArr.length > 0) {
                a6Var3.parseFrom(bArr);
            }
            k3Var.f386554d = a6Var3;
        }
        return 0;
    }
}

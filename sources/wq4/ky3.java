package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ky3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public oz3 f403599d;

    /* renamed from: e */
    public nz3 f403600e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ky3)) {
            return false;
        }
        ky3 ky3Var = (ky3) fVar;
        return oy0.f.a(this.f403599d, ky3Var.f403599d) && oy0.f.a(this.f403600e, ky3Var.f403600e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oz3 oz3Var = this.f403599d;
            if (oz3Var != null) {
                aVar.i(1, oz3Var.computeSize());
                this.f403599d.writeFields(aVar);
            }
            nz3 nz3Var = this.f403600e;
            if (nz3Var != null) {
                aVar.i(2, nz3Var.computeSize());
                this.f403600e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oz3 oz3Var2 = this.f403599d;
            int i17 = oz3Var2 != null ? 0 + gl5.a.i(1, oz3Var2.computeSize()) : 0;
            nz3 nz3Var2 = this.f403600e;
            return nz3Var2 != null ? i17 + gl5.a.i(2, nz3Var2.computeSize()) : i17;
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
        ky3 ky3Var = (ky3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                oz3 oz3Var3 = new oz3();
                if (bArr != null && bArr.length > 0) {
                    oz3Var3.parseFrom(bArr);
                }
                ky3Var.f403599d = oz3Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nz3 nz3Var3 = new nz3();
            if (bArr2 != null && bArr2.length > 0) {
                nz3Var3.parseFrom(bArr2);
            }
            ky3Var.f403600e = nz3Var3;
        }
        return 0;
    }
}

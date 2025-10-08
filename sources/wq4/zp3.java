package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class zp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public aq3 f416310d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof zp3) && oy0.f.a(this.f416310d, ((zp3) fVar).f416310d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aq3 aq3Var = this.f416310d;
            if (aq3Var != null) {
                aVar.i(6, aq3Var.computeSize());
                this.f416310d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            aq3 aq3Var2 = this.f416310d;
            if (aq3Var2 != null) {
                return 0 + gl5.a.i(6, aq3Var2.computeSize());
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
        zp3 zp3Var = (zp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 6) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            aq3 aq3Var3 = new aq3();
            if (bArr != null && bArr.length > 0) {
                aq3Var3.parseFrom(bArr);
            }
            zp3Var.f416310d = aq3Var3;
        }
        return 0;
    }
}

package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class vq1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public uq1 f412736d;

    /* renamed from: e, reason: collision with root package name */
    public wq1 f412737e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vq1)) {
            return false;
        }
        vq1 vq1Var = (vq1) fVar;
        return oy0.f.a(this.f412736d, vq1Var.f412736d) && oy0.f.a(this.f412737e, vq1Var.f412737e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            uq1 uq1Var = this.f412736d;
            if (uq1Var != null) {
                aVar.i(1, uq1Var.computeSize());
                this.f412736d.writeFields(aVar);
            }
            wq1 wq1Var = this.f412737e;
            if (wq1Var != null) {
                aVar.i(2, wq1Var.computeSize());
                this.f412737e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            uq1 uq1Var2 = this.f412736d;
            int i17 = uq1Var2 != null ? 0 + gl5.a.i(1, uq1Var2.computeSize()) : 0;
            wq1 wq1Var2 = this.f412737e;
            return wq1Var2 != null ? i17 + gl5.a.i(2, wq1Var2.computeSize()) : i17;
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
        vq1 vq1Var = (vq1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                uq1 uq1Var3 = new uq1();
                if (bArr != null && bArr.length > 0) {
                    uq1Var3.parseFrom(bArr);
                }
                vq1Var.f412736d = uq1Var3;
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
            wq1 wq1Var3 = new wq1();
            if (bArr2 != null && bArr2.length > 0) {
                wq1Var3.parseFrom(bArr2);
            }
            vq1Var.f412737e = wq1Var3;
        }
        return 0;
    }
}

package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wr3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public fr3 f413657d;

    /* renamed from: e, reason: collision with root package name */
    public ik6 f413658e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wr3)) {
            return false;
        }
        wr3 wr3Var = (wr3) fVar;
        return oy0.f.a(this.BaseResponse, wr3Var.BaseResponse) && oy0.f.a(this.f413657d, wr3Var.f413657d) && oy0.f.a(this.f413658e, wr3Var.f413658e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            fr3 fr3Var = this.f413657d;
            if (fr3Var != null) {
                aVar.i(2, fr3Var.computeSize());
                this.f413657d.writeFields(aVar);
            }
            ik6 ik6Var = this.f413658e;
            if (ik6Var != null) {
                aVar.i(3, ik6Var.computeSize());
                this.f413658e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            fr3 fr3Var2 = this.f413657d;
            if (fr3Var2 != null) {
                i17 += gl5.a.i(2, fr3Var2.computeSize());
            }
            ik6 ik6Var2 = this.f413658e;
            return ik6Var2 != null ? i17 + gl5.a.i(3, ik6Var2.computeSize()) : i17;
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
        wr3 wr3Var = (wr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                wr3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                fr3 fr3Var3 = new fr3();
                if (bArr2 != null && bArr2.length > 0) {
                    fr3Var3.parseFrom(bArr2);
                }
                wr3Var.f413657d = fr3Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            ik6 ik6Var3 = new ik6();
            if (bArr3 != null && bArr3.length > 0) {
                ik6Var3.parseFrom(bArr3);
            }
            wr3Var.f413658e = ik6Var3;
        }
        return 0;
    }
}

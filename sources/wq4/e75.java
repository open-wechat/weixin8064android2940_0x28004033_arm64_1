package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e75 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public x65 f398001d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e75)) {
            return false;
        }
        e75 e75Var = (e75) fVar;
        return oy0.f.a(this.f398001d, e75Var.f398001d) && oy0.f.a(this.BaseResponse, e75Var.BaseResponse);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            x65 x65Var = this.f398001d;
            if (x65Var != null) {
                aVar.i(1, x65Var.computeSize());
                this.f398001d.writeFields(aVar);
            }
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(2, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            x65 x65Var2 = this.f398001d;
            int i17 = x65Var2 != null ? 0 + gl5.a.i(1, x65Var2.computeSize()) : 0;
            kd kdVar2 = this.BaseResponse;
            return kdVar2 != null ? i17 + gl5.a.i(2, kdVar2.computeSize()) : i17;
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
        e75 e75Var = (e75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                x65 x65Var3 = new x65();
                if (bArr != null && bArr.length > 0) {
                    x65Var3.parseFrom(bArr);
                }
                e75Var.f398001d = x65Var3;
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
            kd kdVar3 = new kd();
            if (bArr2 != null && bArr2.length > 0) {
                kdVar3.parseFrom(bArr2);
            }
            e75Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}

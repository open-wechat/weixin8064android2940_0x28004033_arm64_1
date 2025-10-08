package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class u34 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public s34 f411286d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u34)) {
            return false;
        }
        u34 u34Var = (u34) fVar;
        return oy0.f.a(this.BaseResponse, u34Var.BaseResponse) && oy0.f.a(this.f411286d, u34Var.f411286d);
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
            s34 s34Var = this.f411286d;
            if (s34Var != null) {
                aVar.i(10, s34Var.computeSize());
                this.f411286d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            s34 s34Var2 = this.f411286d;
            return s34Var2 != null ? i17 + gl5.a.i(10, s34Var2.computeSize()) : i17;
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
        u34 u34Var = (u34) objArr[1];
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
                u34Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 10) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            s34 s34Var3 = new s34();
            if (bArr2 != null && bArr2.length > 0) {
                s34Var3.parseFrom(bArr2);
            }
            u34Var.f411286d = s34Var3;
        }
        return 0;
    }
}

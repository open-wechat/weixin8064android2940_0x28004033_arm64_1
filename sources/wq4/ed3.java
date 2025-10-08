package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ed3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public la5 f398111d;

    /* renamed from: e, reason: collision with root package name */
    public int f398112e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ed3)) {
            return false;
        }
        ed3 ed3Var = (ed3) fVar;
        return oy0.f.a(this.BaseResponse, ed3Var.BaseResponse) && oy0.f.a(this.f398111d, ed3Var.f398111d) && oy0.f.a(Integer.valueOf(this.f398112e), Integer.valueOf(ed3Var.f398112e));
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
            la5 la5Var = this.f398111d;
            if (la5Var != null) {
                aVar.i(2, la5Var.computeSize());
                this.f398111d.writeFields(aVar);
            }
            aVar.e(3, this.f398112e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            la5 la5Var2 = this.f398111d;
            if (la5Var2 != null) {
                i17 += gl5.a.i(2, la5Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f398112e);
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
        ed3 ed3Var = (ed3) objArr[1];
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
                ed3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            ed3Var.f398112e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            la5 la5Var3 = new la5();
            if (bArr2 != null && bArr2.length > 0) {
                la5Var3.parseFrom(bArr2);
            }
            ed3Var.f398111d = la5Var3;
        }
        return 0;
    }
}

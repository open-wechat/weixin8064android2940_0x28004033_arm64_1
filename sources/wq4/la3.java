package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class la3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403888d;

    /* renamed from: e, reason: collision with root package name */
    public co4 f403889e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof la3)) {
            return false;
        }
        la3 la3Var = (la3) fVar;
        return oy0.f.a(this.BaseResponse, la3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403888d), Integer.valueOf(la3Var.f403888d)) && oy0.f.a(this.f403889e, la3Var.f403889e);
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
            aVar.e(2, this.f403888d);
            co4 co4Var = this.f403889e;
            if (co4Var != null) {
                aVar.i(3, co4Var.computeSize());
                this.f403889e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403888d);
            co4 co4Var2 = this.f403889e;
            return co4Var2 != null ? i17 + gl5.a.i(3, co4Var2.computeSize()) : i17;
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
        la3 la3Var = (la3) objArr[1];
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
                la3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            la3Var.f403888d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            co4 co4Var3 = new co4();
            if (bArr2 != null && bArr2.length > 0) {
                co4Var3.parseFrom(bArr2);
            }
            la3Var.f403889e = co4Var3;
        }
        return 0;
    }
}

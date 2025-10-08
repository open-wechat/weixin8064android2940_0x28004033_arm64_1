package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class dh6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397365d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f397366e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dh6)) {
            return false;
        }
        dh6 dh6Var = (dh6) fVar;
        return oy0.f.a(this.BaseResponse, dh6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f397365d), Integer.valueOf(dh6Var.f397365d)) && oy0.f.a(this.f397366e, dh6Var.f397366e);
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
            aVar.e(2, this.f397365d);
            nh5 nh5Var = this.f397366e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f397366e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f397365d);
            nh5 nh5Var2 = this.f397366e;
            return nh5Var2 != null ? i17 + gl5.a.i(3, nh5Var2.computeSize()) : i17;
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
        dh6 dh6Var = (dh6) objArr[1];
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
                dh6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            dh6Var.f397365d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            dh6Var.f397366e = nh5Var3;
        }
        return 0;
    }
}

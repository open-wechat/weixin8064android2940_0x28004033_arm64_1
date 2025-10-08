package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class to6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f410908d;

    /* renamed from: e, reason: collision with root package name */
    public long f410909e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof to6)) {
            return false;
        }
        to6 to6Var = (to6) fVar;
        return oy0.f.a(this.BaseResponse, to6Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f410908d), Long.valueOf(to6Var.f410908d)) && oy0.f.a(Long.valueOf(this.f410909e), Long.valueOf(to6Var.f410909e));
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
            aVar.h(2, this.f410908d);
            aVar.h(3, this.f410909e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f410908d) + gl5.a.h(3, this.f410909e);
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
        to6 to6Var = (to6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                to6Var.f410908d = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            to6Var.f410909e = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            to6Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}

package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b76 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395358d;

    /* renamed from: e, reason: collision with root package name */
    public int f395359e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b76)) {
            return false;
        }
        b76 b76Var = (b76) fVar;
        return oy0.f.a(this.BaseResponse, b76Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395358d), Integer.valueOf(b76Var.f395358d)) && oy0.f.a(Integer.valueOf(this.f395359e), Integer.valueOf(b76Var.f395359e));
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
            aVar.e(2, this.f395358d);
            aVar.e(3, this.f395359e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395358d) + gl5.a.e(3, this.f395359e);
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
        b76 b76Var = (b76) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                b76Var.f395358d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            b76Var.f395359e = aVar3.g(iIntValue);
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
            b76Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}

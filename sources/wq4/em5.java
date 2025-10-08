package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class em5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f398316d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398317e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof em5)) {
            return false;
        }
        em5 em5Var = (em5) fVar;
        return oy0.f.a(this.BaseResponse, em5Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f398316d), Long.valueOf(em5Var.f398316d)) && oy0.f.a(this.f398317e, em5Var.f398317e);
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
            aVar.h(2, this.f398316d);
            com.tencent.mm.protobuf.g gVar = this.f398317e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f398316d);
            com.tencent.mm.protobuf.g gVar2 = this.f398317e;
            return gVar2 != null ? i17 + gl5.a.b(3, gVar2) : i17;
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
        em5 em5Var = (em5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                em5Var.f398316d = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            em5Var.f398317e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            em5Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}

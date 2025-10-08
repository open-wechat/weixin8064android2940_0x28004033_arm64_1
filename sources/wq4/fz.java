package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fz extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f399510d;

    /* renamed from: e, reason: collision with root package name */
    public int f399511e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fz)) {
            return false;
        }
        fz fzVar = (fz) fVar;
        return oy0.f.a(this.BaseResponse, fzVar.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f399510d), Boolean.valueOf(fzVar.f399510d)) && oy0.f.a(Integer.valueOf(this.f399511e), Integer.valueOf(fzVar.f399511e));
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
            aVar.a(2, this.f399510d);
            aVar.e(3, this.f399511e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f399510d) + gl5.a.e(3, this.f399511e);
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
        fz fzVar = (fz) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                fzVar.f399510d = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            fzVar.f399511e = aVar3.g(iIntValue);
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
            fzVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}

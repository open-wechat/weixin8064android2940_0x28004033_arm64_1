package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ny5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public SnsObject f406133d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ny5)) {
            return false;
        }
        ny5 ny5Var = (ny5) fVar;
        return oy0.f.a(this.BaseResponse, ny5Var.BaseResponse) && oy0.f.a(this.f406133d, ny5Var.f406133d);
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
            SnsObject snsObject = this.f406133d;
            if (snsObject != null) {
                aVar.i(2, snsObject.computeSize());
                this.f406133d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            SnsObject snsObject2 = this.f406133d;
            return snsObject2 != null ? i17 + gl5.a.i(2, snsObject2.computeSize()) : i17;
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
        ny5 ny5Var = (ny5) objArr[1];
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
                ny5Var.BaseResponse = kdVar3;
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
            SnsObject snsObject3 = new SnsObject();
            if (bArr2 != null && bArr2.length > 0) {
                snsObject3.parseFrom(bArr2);
            }
            ny5Var.f406133d = snsObject3;
        }
        return 0;
    }
}

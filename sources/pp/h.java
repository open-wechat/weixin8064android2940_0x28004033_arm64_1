package pp;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class h extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f329301d;

    /* renamed from: e, reason: collision with root package name */
    public n f329302e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.BaseResponse, hVar.BaseResponse) && oy0.f.a(this.f329301d, hVar.f329301d) && oy0.f.a(this.f329302e, hVar.f329302e);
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
            String str = this.f329301d;
            if (str != null) {
                aVar.j(2, str);
            }
            n nVar = this.f329302e;
            if (nVar != null) {
                aVar.i(3, nVar.computeSize());
                this.f329302e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f329301d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            n nVar2 = this.f329302e;
            return nVar2 != null ? i17 + gl5.a.i(3, nVar2.computeSize()) : i17;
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
        h hVar = (h) objArr[1];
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
                hVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hVar.f329301d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            n nVar3 = new n();
            if (bArr2 != null && bArr2.length > 0) {
                nVar3.parseFrom(bArr2);
            }
            hVar.f329302e = nVar3;
        }
        return 0;
    }
}

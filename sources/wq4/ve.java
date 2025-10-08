package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ve extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public kf f412430d;

    /* renamed from: e, reason: collision with root package name */
    public kf f412431e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ve)) {
            return false;
        }
        ve veVar = (ve) fVar;
        return oy0.f.a(this.BaseResponse, veVar.BaseResponse) && oy0.f.a(this.f412430d, veVar.f412430d) && oy0.f.a(this.f412431e, veVar.f412431e);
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
            kf kfVar = this.f412430d;
            if (kfVar != null) {
                aVar.i(2, kfVar.computeSize());
                this.f412430d.writeFields(aVar);
            }
            kf kfVar2 = this.f412431e;
            if (kfVar2 != null) {
                aVar.i(3, kfVar2.computeSize());
                this.f412431e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            kf kfVar3 = this.f412430d;
            if (kfVar3 != null) {
                i17 += gl5.a.i(2, kfVar3.computeSize());
            }
            kf kfVar4 = this.f412431e;
            return kfVar4 != null ? i17 + gl5.a.i(3, kfVar4.computeSize()) : i17;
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
        ve veVar = (ve) objArr[1];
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
                veVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                kf kfVar5 = new kf();
                if (bArr2 != null && bArr2.length > 0) {
                    kfVar5.parseFrom(bArr2);
                }
                veVar.f412430d = kfVar5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            kf kfVar6 = new kf();
            if (bArr3 != null && bArr3.length > 0) {
                kfVar6.parseFrom(bArr3);
            }
            veVar.f412431e = kfVar6;
        }
        return 0;
    }
}

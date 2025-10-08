package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lb3 extends yf5 {

    /* renamed from: d */
    public final LinkedList f403927d = new LinkedList();

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f403928e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f403929f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lb3)) {
            return false;
        }
        lb3 lb3Var = (lb3) fVar;
        return oy0.f.a(this.BaseResponse, lb3Var.BaseResponse) && oy0.f.a(this.f403927d, lb3Var.f403927d) && oy0.f.a(this.f403928e, lb3Var.f403928e) && oy0.f.a(this.f403929f, lb3Var.f403929f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403927d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f403928e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f403929f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar3 = this.f403928e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f403929f;
            return gVar4 != null ? i17 + gl5.a.b(4, gVar4) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        lb3 lb3Var = (lb3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                lb3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                lb3Var.f403928e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            lb3Var.f403929f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            fu4 fu4Var = new fu4();
            if (bArr3 != null && bArr3.length > 0) {
                fu4Var.parseFrom(bArr3);
            }
            lb3Var.f403927d.add(fu4Var);
        }
        return 0;
    }
}

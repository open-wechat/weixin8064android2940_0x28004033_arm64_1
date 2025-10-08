package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yz4 extends yf5 {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f415662d;

    /* renamed from: e */
    public f50 f415663e;

    /* renamed from: f */
    public bq3 f415664f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yz4)) {
            return false;
        }
        yz4 yz4Var = (yz4) fVar;
        return oy0.f.a(this.BaseResponse, yz4Var.BaseResponse) && oy0.f.a(this.f415662d, yz4Var.f415662d) && oy0.f.a(this.f415663e, yz4Var.f415663e) && oy0.f.a(this.f415664f, yz4Var.f415664f);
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
            com.tencent.mm.protobuf.g gVar = this.f415662d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            f50 f50Var = this.f415663e;
            if (f50Var != null) {
                aVar.i(3, f50Var.computeSize());
                this.f415663e.writeFields(aVar);
            }
            bq3 bq3Var = this.f415664f;
            if (bq3Var != null) {
                aVar.i(100, bq3Var.computeSize());
                this.f415664f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f415662d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            f50 f50Var2 = this.f415663e;
            if (f50Var2 != null) {
                i17 += gl5.a.i(3, f50Var2.computeSize());
            }
            bq3 bq3Var2 = this.f415664f;
            return bq3Var2 != null ? i17 + gl5.a.i(100, bq3Var2.computeSize()) : i17;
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
        yz4 yz4Var = (yz4) objArr[1];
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
                yz4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            yz4Var.f415662d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                f50 f50Var3 = new f50();
                if (bArr2 != null && bArr2.length > 0) {
                    f50Var3.parseFrom(bArr2);
                }
                yz4Var.f415663e = f50Var3;
            }
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            bq3 bq3Var3 = new bq3();
            if (bArr3 != null && bArr3.length > 0) {
                bq3Var3.parseFrom(bArr3);
            }
            yz4Var.f415664f = bq3Var3;
        }
        return 0;
    }
}

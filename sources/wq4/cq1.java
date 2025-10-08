package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class cq1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public vq1 f396662d;

    /* renamed from: e, reason: collision with root package name */
    public String f396663e;

    /* renamed from: f, reason: collision with root package name */
    public th1 f396664f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cq1)) {
            return false;
        }
        cq1 cq1Var = (cq1) fVar;
        return oy0.f.a(this.BaseResponse, cq1Var.BaseResponse) && oy0.f.a(this.f396662d, cq1Var.f396662d) && oy0.f.a(this.f396663e, cq1Var.f396663e) && oy0.f.a(this.f396664f, cq1Var.f396664f);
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
            vq1 vq1Var = this.f396662d;
            if (vq1Var != null) {
                aVar.i(2, vq1Var.computeSize());
                this.f396662d.writeFields(aVar);
            }
            String str = this.f396663e;
            if (str != null) {
                aVar.j(3, str);
            }
            th1 th1Var = this.f396664f;
            if (th1Var != null) {
                aVar.i(4, th1Var.computeSize());
                this.f396664f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            vq1 vq1Var2 = this.f396662d;
            if (vq1Var2 != null) {
                i17 += gl5.a.i(2, vq1Var2.computeSize());
            }
            String str2 = this.f396663e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            th1 th1Var2 = this.f396664f;
            return th1Var2 != null ? i17 + gl5.a.i(4, th1Var2.computeSize()) : i17;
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
        cq1 cq1Var = (cq1) objArr[1];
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
                cq1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                vq1 vq1Var3 = new vq1();
                if (bArr2 != null && bArr2.length > 0) {
                    vq1Var3.parseFrom(bArr2);
                }
                cq1Var.f396662d = vq1Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            cq1Var.f396663e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            th1 th1Var3 = new th1();
            if (bArr3 != null && bArr3.length > 0) {
                th1Var3.parseFrom(bArr3);
            }
            cq1Var.f396664f = th1Var3;
        }
        return 0;
    }
}

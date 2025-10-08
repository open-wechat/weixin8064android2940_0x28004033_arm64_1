package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yp1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public lq1 f415392d;

    /* renamed from: e, reason: collision with root package name */
    public mq1 f415393e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yp1)) {
            return false;
        }
        yp1 yp1Var = (yp1) fVar;
        return oy0.f.a(this.BaseResponse, yp1Var.BaseResponse) && oy0.f.a(this.f415392d, yp1Var.f415392d) && oy0.f.a(this.f415393e, yp1Var.f415393e);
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
            lq1 lq1Var = this.f415392d;
            if (lq1Var != null) {
                aVar.i(2, lq1Var.computeSize());
                this.f415392d.writeFields(aVar);
            }
            mq1 mq1Var = this.f415393e;
            if (mq1Var != null) {
                aVar.i(3, mq1Var.computeSize());
                this.f415393e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            lq1 lq1Var2 = this.f415392d;
            if (lq1Var2 != null) {
                i17 += gl5.a.i(2, lq1Var2.computeSize());
            }
            mq1 mq1Var2 = this.f415393e;
            return mq1Var2 != null ? i17 + gl5.a.i(3, mq1Var2.computeSize()) : i17;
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
        yp1 yp1Var = (yp1) objArr[1];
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
                yp1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                lq1 lq1Var3 = new lq1();
                if (bArr2 != null && bArr2.length > 0) {
                    lq1Var3.parseFrom(bArr2);
                }
                yp1Var.f415392d = lq1Var3;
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
            mq1 mq1Var3 = new mq1();
            if (bArr3 != null && bArr3.length > 0) {
                mq1Var3.parseFrom(bArr3);
            }
            yp1Var.f415393e = mq1Var3;
        }
        return 0;
    }
}

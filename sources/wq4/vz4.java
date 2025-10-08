package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class vz4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413002d;

    /* renamed from: e, reason: collision with root package name */
    public mz6 f413003e;

    /* renamed from: f, reason: collision with root package name */
    public bq3 f413004f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vz4)) {
            return false;
        }
        vz4 vz4Var = (vz4) fVar;
        return oy0.f.a(this.BaseResponse, vz4Var.BaseResponse) && oy0.f.a(this.f413002d, vz4Var.f413002d) && oy0.f.a(this.f413003e, vz4Var.f413003e) && oy0.f.a(this.f413004f, vz4Var.f413004f);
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
            com.tencent.mm.protobuf.g gVar = this.f413002d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            mz6 mz6Var = this.f413003e;
            if (mz6Var != null) {
                aVar.i(3, mz6Var.computeSize());
                this.f413003e.writeFields(aVar);
            }
            bq3 bq3Var = this.f413004f;
            if (bq3Var != null) {
                aVar.i(100, bq3Var.computeSize());
                this.f413004f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f413002d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            mz6 mz6Var2 = this.f413003e;
            if (mz6Var2 != null) {
                i17 += gl5.a.i(3, mz6Var2.computeSize());
            }
            bq3 bq3Var2 = this.f413004f;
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
        vz4 vz4Var = (vz4) objArr[1];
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
                vz4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            vz4Var.f413002d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                mz6 mz6Var3 = new mz6();
                if (bArr2 != null && bArr2.length > 0) {
                    mz6Var3.parseFrom(bArr2);
                }
                vz4Var.f413003e = mz6Var3;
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
            vz4Var.f413004f = bq3Var3;
        }
        return 0;
    }
}

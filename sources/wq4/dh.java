package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dh extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public tl3 f397361d;

    /* renamed from: e, reason: collision with root package name */
    public ul3 f397362e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dh)) {
            return false;
        }
        dh dhVar = (dh) fVar;
        return oy0.f.a(this.BaseResponse, dhVar.BaseResponse) && oy0.f.a(this.f397361d, dhVar.f397361d) && oy0.f.a(this.f397362e, dhVar.f397362e);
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
            tl3 tl3Var = this.f397361d;
            if (tl3Var != null) {
                aVar.i(2, tl3Var.computeSize());
                this.f397361d.writeFields(aVar);
            }
            ul3 ul3Var = this.f397362e;
            if (ul3Var != null) {
                aVar.i(3, ul3Var.computeSize());
                this.f397362e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            tl3 tl3Var2 = this.f397361d;
            if (tl3Var2 != null) {
                i17 += gl5.a.i(2, tl3Var2.computeSize());
            }
            ul3 ul3Var2 = this.f397362e;
            return ul3Var2 != null ? i17 + gl5.a.i(3, ul3Var2.computeSize()) : i17;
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
        dh dhVar = (dh) objArr[1];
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
                dhVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                tl3 tl3Var3 = new tl3();
                if (bArr2 != null && bArr2.length > 0) {
                    tl3Var3.parseFrom(bArr2);
                }
                dhVar.f397361d = tl3Var3;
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
            ul3 ul3Var3 = new ul3();
            if (bArr3 != null && bArr3.length > 0) {
                ul3Var3.parseFrom(bArr3);
            }
            dhVar.f397362e = ul3Var3;
        }
        return 0;
    }
}

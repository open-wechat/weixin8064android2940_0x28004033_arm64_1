package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sp4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public pj f410079d;

    /* renamed from: e, reason: collision with root package name */
    public String f410080e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sp4)) {
            return false;
        }
        sp4 sp4Var = (sp4) fVar;
        return oy0.f.a(this.BaseResponse, sp4Var.BaseResponse) && oy0.f.a(this.f410079d, sp4Var.f410079d) && oy0.f.a(this.f410080e, sp4Var.f410080e);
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
            pj pjVar = this.f410079d;
            if (pjVar != null) {
                aVar.i(2, pjVar.computeSize());
                this.f410079d.writeFields(aVar);
            }
            String str = this.f410080e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            pj pjVar2 = this.f410079d;
            if (pjVar2 != null) {
                i17 += gl5.a.i(2, pjVar2.computeSize());
            }
            String str2 = this.f410080e;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        sp4 sp4Var = (sp4) objArr[1];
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
                sp4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            sp4Var.f410080e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            pj pjVar3 = new pj();
            if (bArr2 != null && bArr2.length > 0) {
                pjVar3.parseFrom(bArr2);
            }
            sp4Var.f410079d = pjVar3;
        }
        return 0;
    }
}

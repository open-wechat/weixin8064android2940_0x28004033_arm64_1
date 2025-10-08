package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dh4 extends yf5 {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f397363d;

    /* renamed from: e */
    public String f397364e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dh4)) {
            return false;
        }
        dh4 dh4Var = (dh4) fVar;
        return oy0.f.a(this.BaseResponse, dh4Var.BaseResponse) && oy0.f.a(this.f397363d, dh4Var.f397363d) && oy0.f.a(this.f397364e, dh4Var.f397364e);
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
            com.tencent.mm.protobuf.g gVar = this.f397363d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.f397364e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f397363d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            String str2 = this.f397364e;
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
        dh4 dh4Var = (dh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                dh4Var.f397363d = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            dh4Var.f397364e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            dh4Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}

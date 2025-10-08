package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class av5 extends yf5 {

    /* renamed from: d */
    public final LinkedList f395125d = new LinkedList();

    /* renamed from: e */
    public boolean f395126e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f395127f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof av5)) {
            return false;
        }
        av5 av5Var = (av5) fVar;
        return oy0.f.a(this.BaseResponse, av5Var.BaseResponse) && oy0.f.a(this.f395125d, av5Var.f395125d) && oy0.f.a(Boolean.valueOf(this.f395126e), Boolean.valueOf(av5Var.f395126e)) && oy0.f.a(this.f395127f, av5Var.f395127f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395125d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f395126e);
            com.tencent.mm.protobuf.g gVar = this.f395127f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f395126e);
            com.tencent.mm.protobuf.g gVar2 = this.f395127f;
            return gVar2 != null ? i17 + gl5.a.b(4, gVar2) : i17;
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
        av5 av5Var = (av5) objArr[1];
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
                av5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                av5Var.f395126e = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            av5Var.f395127f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            ow5 ow5Var = new ow5();
            if (bArr3 != null && bArr3.length > 0) {
                ow5Var.parseFrom(bArr3);
            }
            av5Var.f395125d.add(ow5Var);
        }
        return 0;
    }
}

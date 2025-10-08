package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ej3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public xz6 f398235d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398236e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ej3)) {
            return false;
        }
        ej3 ej3Var = (ej3) fVar;
        return oy0.f.a(this.BaseResponse, ej3Var.BaseResponse) && oy0.f.a(this.f398235d, ej3Var.f398235d) && oy0.f.a(this.f398236e, ej3Var.f398236e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398236e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            xz6 xz6Var = this.f398235d;
            if (xz6Var != null) {
                aVar.i(2, xz6Var.computeSize());
                this.f398235d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xz6 xz6Var2 = this.f398235d;
            if (xz6Var2 != null) {
                i17 += gl5.a.i(2, xz6Var2.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList);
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
        ej3 ej3Var = (ej3) objArr[1];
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
                ej3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                xz6 xz6Var3 = new xz6();
                if (bArr3 != null && bArr3.length > 0) {
                    xz6Var3.parseFrom(bArr3);
                }
                ej3Var.f398235d = xz6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            gh0 gh0Var = new gh0();
            if (bArr4 != null && bArr4.length > 0) {
                gh0Var.parseFrom(bArr4);
            }
            ej3Var.f398236e.add(gh0Var);
        }
        return 0;
    }
}

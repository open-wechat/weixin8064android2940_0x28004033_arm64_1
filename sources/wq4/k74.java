package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class k74 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f402951d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f402952e;

    /* renamed from: f, reason: collision with root package name */
    public om0 f402953f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k74)) {
            return false;
        }
        k74 k74Var = (k74) fVar;
        return oy0.f.a(this.BaseResponse, k74Var.BaseResponse) && oy0.f.a(this.f402951d, k74Var.f402951d) && oy0.f.a(Integer.valueOf(this.f402952e), Integer.valueOf(k74Var.f402952e)) && oy0.f.a(this.f402953f, k74Var.f402953f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402951d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f402952e);
            om0 om0Var = this.f402953f;
            if (om0Var != null) {
                aVar.i(4, om0Var.computeSize());
                this.f402953f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f402952e);
            om0 om0Var2 = this.f402953f;
            return om0Var2 != null ? i17 + gl5.a.i(4, om0Var2.computeSize()) : i17;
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
        k74 k74Var = (k74) objArr[1];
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
                k74Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                lt5 lt5Var = new lt5();
                if (bArr3 != null && bArr3.length > 0) {
                    lt5Var.parseFrom(bArr3);
                }
                k74Var.f402951d.add(lt5Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            k74Var.f402952e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            om0 om0Var3 = new om0();
            if (bArr4 != null && bArr4.length > 0) {
                om0Var3.parseFrom(bArr4);
            }
            k74Var.f402953f = om0Var3;
        }
        return 0;
    }
}

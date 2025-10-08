package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ng3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public ij6 f405637d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f405638e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f405639f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ng3)) {
            return false;
        }
        ng3 ng3Var = (ng3) fVar;
        return oy0.f.a(this.BaseResponse, ng3Var.BaseResponse) && oy0.f.a(this.f405637d, ng3Var.f405637d) && oy0.f.a(this.f405638e, ng3Var.f405638e) && oy0.f.a(Integer.valueOf(this.f405639f), Integer.valueOf(ng3Var.f405639f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405638e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            ij6 ij6Var = this.f405637d;
            if (ij6Var != null) {
                aVar.i(2, ij6Var.computeSize());
                this.f405637d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f405639f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ij6 ij6Var2 = this.f405637d;
            if (ij6Var2 != null) {
                i17 += gl5.a.i(2, ij6Var2.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f405639f);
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
        ng3 ng3Var = (ng3) objArr[1];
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
                ng3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                ij6 ij6Var3 = new ij6();
                if (bArr3 != null && bArr3.length > 0) {
                    ij6Var3.parseFrom(bArr3);
                }
                ng3Var.f405637d = ij6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            ng3Var.f405639f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            qi6 qi6Var = new qi6();
            if (bArr4 != null && bArr4.length > 0) {
                qi6Var.parseFrom(bArr4);
            }
            ng3Var.f405638e.add(qi6Var);
        }
        return 0;
    }
}

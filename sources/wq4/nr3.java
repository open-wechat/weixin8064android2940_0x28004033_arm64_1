package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nr3 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public int f405946e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f405945d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f405947f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nr3)) {
            return false;
        }
        nr3 nr3Var = (nr3) fVar;
        return oy0.f.a(this.BaseResponse, nr3Var.BaseResponse) && oy0.f.a(this.f405945d, nr3Var.f405945d) && oy0.f.a(Integer.valueOf(this.f405946e), Integer.valueOf(nr3Var.f405946e)) && oy0.f.a(this.f405947f, nr3Var.f405947f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405947f;
        LinkedList linkedList2 = this.f405945d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.e(3, this.f405946e);
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.e(3, this.f405946e) + gl5.a.g(4, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        nr3 nr3Var = (nr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                nr3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                nr3Var.f405946e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            nr3Var.f405947f.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            jl jlVar = new jl();
            if (bArr3 != null && bArr3.length > 0) {
                jlVar.parseFrom(bArr3);
            }
            nr3Var.f405945d.add(jlVar);
        }
        return 0;
    }
}

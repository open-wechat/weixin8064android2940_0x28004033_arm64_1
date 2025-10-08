package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rn0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f409177d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f409178e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409179f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rn0)) {
            return false;
        }
        rn0 rn0Var = (rn0) fVar;
        return oy0.f.a(this.BaseResponse, rn0Var.BaseResponse) && oy0.f.a(this.f409177d, rn0Var.f409177d) && oy0.f.a(Integer.valueOf(this.f409178e), Integer.valueOf(rn0Var.f409178e)) && oy0.f.a(this.f409179f, rn0Var.f409179f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409177d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f409178e);
            com.tencent.mm.protobuf.g gVar = this.f409179f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f409178e);
            com.tencent.mm.protobuf.g gVar2 = this.f409179f;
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
        rn0 rn0Var = (rn0) objArr[1];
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
                rn0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                rn0Var.f409178e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            rn0Var.f409179f = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            a82 a82Var = new a82();
            if (bArr3 != null && bArr3.length > 0) {
                a82Var.parseFrom(bArr3);
            }
            rn0Var.f409177d.add(a82Var);
        }
        return 0;
    }
}

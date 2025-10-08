package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class rm5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409172d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f409173e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f409174f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rm5)) {
            return false;
        }
        rm5 rm5Var = (rm5) fVar;
        return oy0.f.a(this.BaseResponse, rm5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409172d), Integer.valueOf(rm5Var.f409172d)) && oy0.f.a(this.f409173e, rm5Var.f409173e) && oy0.f.a(Integer.valueOf(this.f409174f), Integer.valueOf(rm5Var.f409174f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409173e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409172d);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f409174f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409172d) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f409174f);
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
        rm5 rm5Var = (rm5) objArr[1];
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
                rm5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rm5Var.f409172d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            rm5Var.f409174f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            qa4 qa4Var = new qa4();
            if (bArr3 != null && bArr3.length > 0) {
                qa4Var.parseFrom(bArr3);
            }
            rm5Var.f409173e.add(qa4Var);
        }
        return 0;
    }
}

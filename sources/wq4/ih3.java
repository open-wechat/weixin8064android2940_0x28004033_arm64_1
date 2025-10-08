package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ih3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401582d;

    /* renamed from: e, reason: collision with root package name */
    public int f401583e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f401584f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ih3)) {
            return false;
        }
        ih3 ih3Var = (ih3) fVar;
        return oy0.f.a(this.BaseResponse, ih3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f401582d), Integer.valueOf(ih3Var.f401582d)) && oy0.f.a(Integer.valueOf(this.f401583e), Integer.valueOf(ih3Var.f401583e)) && oy0.f.a(this.f401584f, ih3Var.f401584f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401584f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f401582d);
            aVar.e(3, this.f401583e);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401582d) + gl5.a.e(3, this.f401583e) + gl5.a.g(4, 8, linkedList);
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
        ih3 ih3Var = (ih3) objArr[1];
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
                ih3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ih3Var.f401582d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ih3Var.f401583e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            wj6 wj6Var = new wj6();
            if (bArr3 != null && bArr3.length > 0) {
                wj6Var.parseFrom(bArr3);
            }
            ih3Var.f401584f.add(wj6Var);
        }
        return 0;
    }
}

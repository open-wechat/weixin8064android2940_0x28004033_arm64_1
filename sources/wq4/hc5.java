package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hc5 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400732e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f400731d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f400733f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hc5)) {
            return false;
        }
        hc5 hc5Var = (hc5) fVar;
        return oy0.f.a(this.BaseResponse, hc5Var.BaseResponse) && oy0.f.a(this.f400731d, hc5Var.f400731d) && oy0.f.a(this.f400732e, hc5Var.f400732e) && oy0.f.a(this.f400733f, hc5Var.f400733f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400733f;
        LinkedList linkedList2 = this.f400731d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 3, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f400732e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 3, linkedList2);
            com.tencent.mm.protobuf.g gVar2 = this.f400732e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.g(4, 8, linkedList);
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
        hc5 hc5Var = (hc5) objArr[1];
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
                hc5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hc5Var.f400731d.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            hc5Var.f400732e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            ec5 ec5Var = new ec5();
            if (bArr3 != null && bArr3.length > 0) {
                ec5Var.parseFrom(bArr3);
            }
            hc5Var.f400733f.add(ec5Var);
        }
        return 0;
    }
}

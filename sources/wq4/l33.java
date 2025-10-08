package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l33 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f403714d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f403715e;

    /* renamed from: f, reason: collision with root package name */
    public int f403716f;

    /* renamed from: g, reason: collision with root package name */
    public int f403717g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l33)) {
            return false;
        }
        l33 l33Var = (l33) fVar;
        return oy0.f.a(this.BaseResponse, l33Var.BaseResponse) && oy0.f.a(this.f403714d, l33Var.f403714d) && oy0.f.a(Integer.valueOf(this.f403715e), Integer.valueOf(l33Var.f403715e)) && oy0.f.a(Integer.valueOf(this.f403716f), Integer.valueOf(l33Var.f403716f)) && oy0.f.a(Integer.valueOf(this.f403717g), Integer.valueOf(l33Var.f403717g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403714d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            aVar.e(3, this.f403715e);
            aVar.e(4, this.f403716f);
            aVar.e(5, this.f403717g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.e(3, this.f403715e) + gl5.a.e(4, this.f403716f) + gl5.a.e(5, this.f403717g);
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
        l33 l33Var = (l33) objArr[1];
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
                l33Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            l33Var.f403714d.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            l33Var.f403715e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            l33Var.f403716f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        l33Var.f403717g = aVar3.g(iIntValue);
        return 0;
    }
}

package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rp3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409214d;

    /* renamed from: e, reason: collision with root package name */
    public int f409215e;

    /* renamed from: f, reason: collision with root package name */
    public int f409216f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f409217g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rp3)) {
            return false;
        }
        rp3 rp3Var = (rp3) fVar;
        return oy0.f.a(this.BaseResponse, rp3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f409214d), Integer.valueOf(rp3Var.f409214d)) && oy0.f.a(Integer.valueOf(this.f409215e), Integer.valueOf(rp3Var.f409215e)) && oy0.f.a(Integer.valueOf(this.f409216f), Integer.valueOf(rp3Var.f409216f)) && oy0.f.a(this.f409217g, rp3Var.f409217g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409217g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f409214d);
            aVar.e(3, this.f409215e);
            aVar.e(4, this.f409216f);
            aVar.g(5, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409214d) + gl5.a.e(3, this.f409215e) + gl5.a.e(4, this.f409216f) + gl5.a.g(5, 1, linkedList);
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
        rp3 rp3Var = (rp3) objArr[1];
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
                rp3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rp3Var.f409214d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rp3Var.f409215e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            rp3Var.f409216f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        rp3Var.f409217g.add(aVar3.k(iIntValue));
        return 0;
    }
}

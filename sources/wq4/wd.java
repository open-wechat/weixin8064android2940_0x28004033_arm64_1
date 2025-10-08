package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wd extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413294d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f413295e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wd)) {
            return false;
        }
        wd wdVar = (wd) fVar;
        return oy0.f.a(this.BaseResponse, wdVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413294d), Integer.valueOf(wdVar.f413294d)) && oy0.f.a(this.f413295e, wdVar.f413295e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f413294d);
            aVar.k(3, 2, this.f413295e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413294d) + gl5.a.k(3, 2, this.f413295e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413295e.clear();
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
        wd wdVar = (wd) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                wdVar.f413294d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            byte[] bArr2 = aVar3.d(iIntValue).f181696a;
            jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
            LinkedList linkedList = new LinkedList();
            while (aVar4.f280927c < aVar4.f280926b) {
                linkedList.add(Integer.valueOf(aVar4.f()));
            }
            wdVar.f413295e = linkedList;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr3 = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr3 != null && bArr3.length > 0) {
                kdVar3.parseFrom(bArr3);
            }
            wdVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}

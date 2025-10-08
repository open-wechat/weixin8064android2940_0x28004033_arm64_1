package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tz extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f411165d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f411166e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tz)) {
            return false;
        }
        tz tzVar = (tz) fVar;
        return oy0.f.a(this.BaseResponse, tzVar.BaseResponse) && oy0.f.a(this.f411165d, tzVar.f411165d) && oy0.f.a(Integer.valueOf(this.f411166e), Integer.valueOf(tzVar.f411166e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411165d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            aVar.e(3, this.f411166e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.e(3, this.f411166e);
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
        tz tzVar = (tz) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                tzVar.f411165d.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            tzVar.f411166e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr2 != null && bArr2.length > 0) {
                kdVar3.parseFrom(bArr2);
            }
            tzVar.BaseResponse = kdVar3;
        }
        return 0;
    }
}

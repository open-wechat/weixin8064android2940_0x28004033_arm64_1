package uq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375151d;

    /* renamed from: e, reason: collision with root package name */
    public int f375152e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f375153f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(Integer.valueOf(this.f375151d), Integer.valueOf(mVar.f375151d)) && oy0.f.a(Integer.valueOf(this.f375152e), Integer.valueOf(mVar.f375152e)) && oy0.f.a(this.f375153f, mVar.f375153f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f375153f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375151d);
            aVar.e(2, this.f375152e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f375151d) + 0 + gl5.a.e(2, this.f375152e) + gl5.a.g(3, 8, linkedList);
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
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mVar.f375151d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mVar.f375152e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            n nVar = new n();
            if (bArr2 != null && bArr2.length > 0) {
                nVar.parseFrom(bArr2);
            }
            mVar.f375153f.add(nVar);
        }
        return 0;
    }
}

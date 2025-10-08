package sv1;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c f359346d;

    /* renamed from: e, reason: collision with root package name */
    public int f359347e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.f359346d, mVar.f359346d) && oy0.f.a(Integer.valueOf(this.f359347e), Integer.valueOf(mVar.f359347e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f359346d;
            if (cVar != null) {
                aVar.i(1, cVar.computeSize());
                this.f359346d.writeFields(aVar);
            }
            aVar.e(2, this.f359347e);
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f359346d;
            return (cVar2 != null ? 0 + gl5.a.i(1, cVar2.computeSize()) : 0) + gl5.a.e(2, this.f359347e);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            mVar.f359347e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            c cVar3 = new c();
            if (bArr != null && bArr.length > 0) {
                cVar3.parseFrom(bArr);
            }
            mVar.f359346d = cVar3;
        }
        return 0;
    }
}

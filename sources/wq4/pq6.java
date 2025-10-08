package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class pq6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f407577d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof pq6) && oy0.f.a(this.f407577d, ((pq6) fVar).f407577d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f407577d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f407577d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var2 = this.f407577d;
            if (oh5Var2 != null) {
                return 0 + gl5.a.i(1, oh5Var2.computeSize());
            }
            return 0;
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
        pq6 pq6Var = (pq6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr != null && bArr.length > 0) {
                oh5Var3.b(bArr);
            }
            pq6Var.f407577d = oh5Var3;
        }
        return 0;
    }
}

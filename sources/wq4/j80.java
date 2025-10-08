package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public oh5 f402159d;

    /* renamed from: e */
    public int f402160e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j80)) {
            return false;
        }
        j80 j80Var = (j80) fVar;
        return oy0.f.a(this.f402159d, j80Var.f402159d) && oy0.f.a(Integer.valueOf(this.f402160e), Integer.valueOf(j80Var.f402160e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f402159d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f402159d.writeFields(aVar);
            }
            aVar.e(2, this.f402160e);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var2 = this.f402159d;
            return (oh5Var2 != null ? 0 + gl5.a.i(1, oh5Var2.computeSize()) : 0) + gl5.a.e(2, this.f402160e);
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
        j80 j80Var = (j80) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            j80Var.f402160e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr != null && bArr.length > 0) {
                oh5Var3.b(bArr);
            }
            j80Var.f402159d = oh5Var3;
        }
        return 0;
    }
}

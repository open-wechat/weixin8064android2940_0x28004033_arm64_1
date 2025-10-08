package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class an4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q96 f394922d;

    /* renamed from: e, reason: collision with root package name */
    public int f394923e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof an4)) {
            return false;
        }
        an4 an4Var = (an4) fVar;
        return oy0.f.a(this.f394922d, an4Var.f394922d) && oy0.f.a(Integer.valueOf(this.f394923e), Integer.valueOf(an4Var.f394923e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f394922d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f394922d.writeFields(aVar);
            }
            aVar.e(2, this.f394923e);
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var2 = this.f394922d;
            return (q96Var2 != null ? 0 + gl5.a.i(1, q96Var2.computeSize()) : 0) + gl5.a.e(2, this.f394923e);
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
        an4 an4Var = (an4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            an4Var.f394923e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            q96 q96Var3 = new q96();
            if (bArr != null && bArr.length > 0) {
                q96Var3.parseFrom(bArr);
            }
            an4Var.f394922d = q96Var3;
        }
        return 0;
    }
}

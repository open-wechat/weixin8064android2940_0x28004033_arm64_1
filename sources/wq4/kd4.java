package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kd4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f403057d;

    /* renamed from: e, reason: collision with root package name */
    public int f403058e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kd4)) {
            return false;
        }
        kd4 kd4Var = (kd4) fVar;
        return oy0.f.a(this.f403057d, kd4Var.f403057d) && oy0.f.a(Integer.valueOf(this.f403058e), Integer.valueOf(kd4Var.f403058e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f403057d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f403057d.writeFields(aVar);
            }
            aVar.e(2, this.f403058e);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var2 = this.f403057d;
            return (oh5Var2 != null ? 0 + gl5.a.i(1, oh5Var2.computeSize()) : 0) + gl5.a.e(2, this.f403058e);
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
        kd4 kd4Var = (kd4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            kd4Var.f403058e = aVar3.g(iIntValue);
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
            kd4Var.f403057d = oh5Var3;
        }
        return 0;
    }
}

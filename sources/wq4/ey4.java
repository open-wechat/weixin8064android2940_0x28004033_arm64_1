package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ey4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f398627d;

    /* renamed from: e, reason: collision with root package name */
    public xa0 f398628e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ey4)) {
            return false;
        }
        ey4 ey4Var = (ey4) fVar;
        return oy0.f.a(Boolean.valueOf(this.f398627d), Boolean.valueOf(ey4Var.f398627d)) && oy0.f.a(this.f398628e, ey4Var.f398628e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f398627d);
            xa0 xa0Var = this.f398628e;
            if (xa0Var != null) {
                aVar.i(2, xa0Var.computeSize());
                this.f398628e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f398627d) + 0;
            xa0 xa0Var2 = this.f398628e;
            return xa0Var2 != null ? iA + gl5.a.i(2, xa0Var2.computeSize()) : iA;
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
        ey4 ey4Var = (ey4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ey4Var.f398627d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xa0 xa0Var3 = new xa0();
            if (bArr != null && bArr.length > 0) {
                xa0Var3.parseFrom(bArr);
            }
            ey4Var.f398628e = xa0Var3;
        }
        return 0;
    }
}

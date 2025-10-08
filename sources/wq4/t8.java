package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rn0.i0 f410549d;

    /* renamed from: e, reason: collision with root package name */
    public long f410550e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t8)) {
            return false;
        }
        t8 t8Var = (t8) fVar;
        return oy0.f.a(this.f410549d, t8Var.f410549d) && oy0.f.a(Long.valueOf(this.f410550e), Long.valueOf(t8Var.f410550e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rn0.i0 i0Var = this.f410549d;
            if (i0Var != null) {
                aVar.i(1, i0Var.computeSize());
                this.f410549d.writeFields(aVar);
            }
            aVar.h(2, this.f410550e);
            return 0;
        }
        if (i16 == 1) {
            rn0.i0 i0Var2 = this.f410549d;
            return (i0Var2 != null ? 0 + gl5.a.i(1, i0Var2.computeSize()) : 0) + gl5.a.h(2, this.f410550e);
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
        t8 t8Var = (t8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            t8Var.f410550e = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            rn0.i0 i0Var3 = new rn0.i0();
            if (bArr != null && bArr.length > 0) {
                i0Var3.parseFrom(bArr);
            }
            t8Var.f410549d = i0Var3;
        }
        return 0;
    }
}

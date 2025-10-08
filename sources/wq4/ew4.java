package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ew4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rv3 f398556d;

    /* renamed from: e, reason: collision with root package name */
    public int f398557e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ew4)) {
            return false;
        }
        ew4 ew4Var = (ew4) fVar;
        return oy0.f.a(this.f398556d, ew4Var.f398556d) && oy0.f.a(Integer.valueOf(this.f398557e), Integer.valueOf(ew4Var.f398557e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rv3 rv3Var = this.f398556d;
            if (rv3Var != null) {
                aVar.i(1, rv3Var.computeSize());
                this.f398556d.writeFields(aVar);
            }
            aVar.e(2, this.f398557e);
            return 0;
        }
        if (i16 == 1) {
            rv3 rv3Var2 = this.f398556d;
            return (rv3Var2 != null ? 0 + gl5.a.i(1, rv3Var2.computeSize()) : 0) + gl5.a.e(2, this.f398557e);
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
        ew4 ew4Var = (ew4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            ew4Var.f398557e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            rv3 rv3Var3 = new rv3();
            if (bArr != null && bArr.length > 0) {
                rv3Var3.parseFrom(bArr);
            }
            ew4Var.f398556d = rv3Var3;
        }
        return 0;
    }
}

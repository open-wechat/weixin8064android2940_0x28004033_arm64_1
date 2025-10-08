package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public x2 f386837d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof v2) && oy0.f.a(this.f386837d, ((v2) fVar).f386837d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            x2 x2Var = this.f386837d;
            if (x2Var != null) {
                aVar.i(1, x2Var.computeSize());
                this.f386837d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            x2 x2Var2 = this.f386837d;
            if (x2Var2 != null) {
                return 0 + gl5.a.i(1, x2Var2.computeSize());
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
        v2 v2Var = (v2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            x2 x2Var3 = new x2();
            if (bArr != null && bArr.length > 0) {
                x2Var3.parseFrom(bArr);
            }
            v2Var.f386837d = x2Var3;
        }
        return 0;
    }
}

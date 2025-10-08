package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ly6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oy6 f404519d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof ly6) && oy0.f.a(this.f404519d, ((ly6) fVar).f404519d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oy6 oy6Var = this.f404519d;
            if (oy6Var != null) {
                aVar.i(4, oy6Var.computeSize());
                this.f404519d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oy6 oy6Var2 = this.f404519d;
            if (oy6Var2 != null) {
                return 0 + gl5.a.i(4, oy6Var2.computeSize());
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
        ly6 ly6Var = (ly6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oy6 oy6Var3 = new oy6();
            if (bArr != null && bArr.length > 0) {
                oy6Var3.parseFrom(bArr);
            }
            ly6Var.f404519d = oy6Var3;
        }
        return 0;
    }
}

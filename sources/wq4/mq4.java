package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public c20 f405106d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof mq4) && oy0.f.a(this.f405106d, ((mq4) fVar).f405106d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c20 c20Var = this.f405106d;
            if (c20Var != null) {
                aVar.i(1, c20Var.computeSize());
                this.f405106d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            c20 c20Var2 = this.f405106d;
            if (c20Var2 != null) {
                return 0 + gl5.a.i(1, c20Var2.computeSize());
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
        mq4 mq4Var = (mq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            c20 c20Var3 = new c20();
            if (bArr != null && bArr.length > 0) {
                c20Var3.parseFrom(bArr);
            }
            mq4Var.f405106d = c20Var3;
        }
        return 0;
    }
}

package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public s27 f413105d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof w27) && oy0.f.a(this.f413105d, ((w27) fVar).f413105d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f413105d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f413105d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f413105d;
            if (s27Var2 != null) {
                return 0 + gl5.a.i(1, s27Var2.computeSize());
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
        w27 w27Var = (w27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s27 s27Var3 = new s27();
            if (bArr != null && bArr.length > 0) {
                s27Var3.parseFrom(bArr);
            }
            w27Var.f413105d = s27Var3;
        }
        return 0;
    }
}

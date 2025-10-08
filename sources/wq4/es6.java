package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class es6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xq6 f398489d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof es6) && oy0.f.a(this.f398489d, ((es6) fVar).f398489d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xq6 xq6Var = this.f398489d;
            if (xq6Var != null) {
                aVar.i(1, xq6Var.computeSize());
                this.f398489d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            xq6 xq6Var2 = this.f398489d;
            if (xq6Var2 != null) {
                return 0 + gl5.a.i(1, xq6Var2.computeSize());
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
        es6 es6Var = (es6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xq6 xq6Var3 = new xq6();
            if (bArr != null && bArr.length > 0) {
                xq6Var3.parseFrom(bArr);
            }
            es6Var.f398489d = xq6Var3;
        }
        return 0;
    }
}

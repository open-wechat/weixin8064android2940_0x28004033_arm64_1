package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jl4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public b4 f402519d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof jl4) && oy0.f.a(this.f402519d, ((jl4) fVar).f402519d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            b4 b4Var = this.f402519d;
            if (b4Var != null) {
                aVar.i(1, b4Var.computeSize());
                this.f402519d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            b4 b4Var2 = this.f402519d;
            if (b4Var2 != null) {
                return 0 + gl5.a.i(1, b4Var2.computeSize());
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
        jl4 jl4Var = (jl4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            b4 b4Var3 = new b4();
            if (bArr != null && bArr.length > 0) {
                b4Var3.parseFrom(bArr);
            }
            jl4Var.f402519d = b4Var3;
        }
        return 0;
    }
}
